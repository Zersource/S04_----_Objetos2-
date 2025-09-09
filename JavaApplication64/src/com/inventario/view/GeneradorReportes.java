package com.inventario.view;

import com.inventario.model.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;


public class GeneradorReportes {
    
    public void mostrarListaProductos(List<Producto> productos) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos para mostrar.");
            return;
        }
        
        NumberFormat formato = NumberFormat.getNumberInstance(new Locale("es", "CL"));
        
        System.out.println("\n" + "=".repeat(140));
        System.out.printf("%-10s %-30s %-20s %-8s %-25s %-15s%n", 
                         "CÓDIGO", "NOMBRE", "PRECIO (CLP)", "STOCK", "CATEGORÍA", "ESTADO");
        System.out.println("=".repeat(140));
        
        for (Producto producto : productos) {
            String estado = producto.estaEnStockCritico() ? "CRÍTICO" : "NORMAL";
            String precioFormateado = "$" + formato.format((int)producto.getPrecio());
            
            System.out.printf("%-10s %-30s %-20s %-8d %-25s %-15s%n",
                            producto.getCodigo(),
                            truncarTexto(producto.getNombre(), 30),
                            precioFormateado,
                            producto.getCantidad(),
                            producto.getCategoria().getDescripcion(),
                            estado);
        }
        System.out.println("=".repeat(140));
        System.out.println("Total de productos mostrados: " + productos.size());
    }
    
    public void generarReporteStockCritico(List<Producto> productosStockCritico) {
        NumberFormat formato = NumberFormat.getNumberInstance(new Locale("es", "CL"));
        
        System.out.println("\nREPORTE DE STOCK CRÍTICO");
        System.out.println("=".repeat(50));
        
        if (productosStockCritico.isEmpty()) {
            System.out.println("No hay productos con stock crítico.");
        } else {
            System.out.println("Los siguientes productos requieren reabastecimiento:");
            mostrarListaProductos(productosStockCritico);
            
            double valorEnRiesgo = productosStockCritico.stream()
                    .mapToDouble(p -> p.getPrecio() * p.getCantidad())
                    .sum();
            System.out.println("Valor total en riesgo: $" + formato.format((int)valorEnRiesgo));
        }
    }
    
    public void generarReportePorCategorias(Map<CategoriaProducto, Integer> estadisticas) {
        System.out.println("\nREPORTE POR CATEGORÍAS");
        System.out.println("=".repeat(60));
        
        if (estadisticas.isEmpty()) {
            System.out.println("No hay datos para mostrar.");
            return;
        }
        
        System.out.printf("%-25s %-15s %-15s%n", "CATEGORÍA", "CANTIDAD", "PORCENTAJE");
        System.out.println("-".repeat(60));
        
        int totalUnidades = estadisticas.values().stream().mapToInt(Integer::intValue).sum();
        
        estadisticas.entrySet().stream()
                .sorted(Map.Entry.<CategoriaProducto, Integer>comparingByValue().reversed())
                .forEach(entry -> {
                    double porcentaje = (entry.getValue() * 100.0) / totalUnidades;
                    System.out.printf("%-25s %-15d %-15.1f%%%n",
                                    entry.getKey().getDescripcion(),
                                    entry.getValue(),
                                    porcentaje);
                });
        
        System.out.println("-".repeat(60));
        System.out.printf("TOTAL: %-34d%n", totalUnidades);
    }
    
    private String truncarTexto(String texto, int maxLength) {
        if (texto.length() <= maxLength) {
            return texto;
        }
        return texto.substring(0, maxLength - 3) + "...";
    }
}