package com.inventario.view;

import com.inventario.controller.GestorInventario;
import com.inventario.model.*;
import java.text.NumberFormat;
import java.util.*;


public class MenuPrincipal {
    private GestorInventario gestor;
    private Scanner scanner;
    private GeneradorReportes generadorReportes;
    
    public MenuPrincipal() {
        this.gestor = new GestorInventario();
        this.scanner = new Scanner(System.in);
        this.generadorReportes = new GeneradorReportes();
    }
    
    public void ejecutar() {
        boolean continuar = true;
        
        System.out.println("=== SISTEMA DE GESTIÓN DE INVENTARIO ===");
        System.out.println("Bienvenido al sistema de inventario");
        
        while (continuar) {
            mostrarMenu();
            int opcion = leerOpcion();
            continuar = procesarOpcion(opcion);
        }
        
        System.out.println("¡Gracias por usar el sistema!");
        scanner.close();
    }
    
    private void mostrarMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           MENÚ PRINCIPAL");
        System.out.println("=".repeat(50));
        System.out.println("1. Agregar producto");
        System.out.println("2. Buscar productos");
        System.out.println("3. Actualizar stock");
        System.out.println("4. Eliminar producto");
        System.out.println("5. Listar todos los productos");
        System.out.println("6. Reportes");
        System.out.println("7. Estadísticas");
        System.out.println("0. Salir");
        System.out.println("=".repeat(50));
        System.out.print("Seleccione una opción: ");
    }
    
    private int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private boolean procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                agregarProducto();
                break;
            case 2:
                buscarProductos();
                break;
            case 3:
                actualizarStock();
                break;
            case 4:
                eliminarProducto();
                break;
            case 5:
                listarTodosLosProductos();
                break;
            case 6:
                mostrarMenuReportes();
                break;
            case 7:
                mostrarEstadisticas();
                break;
            case 0:
                return false;
            default:
                System.out.println("Opción inválida. Intente nuevamente.");
        }
        return true;
    }
    
    private void agregarProducto() {
        System.out.println("\n--- AGREGAR NUEVO PRODUCTO ---");
        
        System.out.print("Código del producto: ");
        String codigo = scanner.nextLine().trim();
        
        System.out.print("Nombre del producto: ");
        String nombre = scanner.nextLine().trim();
        
        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine().trim();
        
        System.out.print("Precio (pesos chilenos): $");
        double precio;
        try {
            precio = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Precio inválido. Ingrese solo números.");
            return;
        }
        
        System.out.print("Cantidad inicial: ");
        int cantidad;
        try {
            cantidad = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Cantidad inválida.");
            return;
        }
        
        CategoriaProducto categoria = seleccionarCategoria();
        if (categoria == null) return;
        
        System.out.print("Stock mínimo (Enter para default 5): ");
        String stockMinimoStr = scanner.nextLine().trim();
        int stockMinimo = stockMinimoStr.isEmpty() ? 5 : Integer.parseInt(stockMinimoStr);
        
        if (gestor.agregarProducto(codigo, nombre, descripcion, precio, cantidad, categoria, stockMinimo)) {
            System.out.println("Producto agregado exitosamente.");
        } else {
            System.out.println("Error al agregar producto. Verifique que el código no esté duplicado.");
        }
    }
    
    private CategoriaProducto seleccionarCategoria() {
        System.out.println("\nCategorías disponibles:");
        CategoriaProducto[] categorias = CategoriaProducto.values();
        for (int i = 0; i < categorias.length; i++) {
            System.out.println((i + 1) + ". " + categorias[i].getDescripcion());
        }
        
        System.out.print("Seleccione categoría (1-" + categorias.length + "): ");
        try {
            int seleccion = Integer.parseInt(scanner.nextLine()) - 1;
            if (seleccion >= 0 && seleccion < categorias.length) {
                return categorias[seleccion];
            }
        } catch (NumberFormatException e) {
            
        }
        
        System.out.println("Categoría inválida.");
        return null;
    }
    
    private void buscarProductos() {
        System.out.println("\n--- BUSCAR PRODUCTOS ---");
        System.out.println("1. Por código");
        System.out.println("2. Por nombre");
        System.out.println("3. Por categoría");
        System.out.print("Seleccione tipo de búsqueda: ");
        
        int tipo = leerOpcion();
        String criterio, valor;
        
        switch (tipo) {
            case 1:
                criterio = "codigo";
                System.out.print("Ingrese código: ");
                valor = scanner.nextLine().trim();
                break;
            case 2:
                criterio = "nombre";
                System.out.print("Ingrese nombre (búsqueda parcial): ");
                valor = scanner.nextLine().trim();
                break;
            case 3:
                criterio = "categoria";
                CategoriaProducto cat = seleccionarCategoria();
                if (cat == null) return;
                valor = cat.name();
                break;
            default:
                System.out.println("Opción inválida.");
                return;
        }
        
        List<Producto> resultados = gestor.buscarProductos(criterio, valor);
        
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron productos.");
        } else {
            System.out.println("\nProductos encontrados (" + resultados.size() + "):");
            generadorReportes.mostrarListaProductos(resultados);
        }
    }
    
    private void actualizarStock() {
        System.out.println("\n--- ACTUALIZAR STOCK ---");
        System.out.print("Código del producto: ");
        String codigo = scanner.nextLine().trim();
        
        Producto producto = gestor.getInventario().buscarProductoPorCodigo(codigo);
        if (producto == null) {
            System.out.println("Producto no encontrado.");
            return;
        }
        
        System.out.println("Producto actual: " + producto);
        System.out.print("Nueva cantidad: ");
        
        try {
            int nuevaCantidad = Integer.parseInt(scanner.nextLine());
            if (gestor.actualizarStock(codigo, nuevaCantidad)) {
                System.out.println("Stock actualizado exitosamente.");
            } else {
                System.out.println("Error al actualizar stock.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Cantidad inválida.");
        }
    }
    
    private void eliminarProducto() {
        System.out.println("\n--- ELIMINAR PRODUCTO ---");
        System.out.print("Código del producto a eliminar: ");
        String codigo = scanner.nextLine().trim();
        
        Producto producto = gestor.getInventario().buscarProductoPorCodigo(codigo);
        if (producto == null) {
            System.out.println("Producto no encontrado.");
            return;
        }
        
        System.out.println("Producto a eliminar: " + producto);
        System.out.print("¿Está seguro? (S/N): ");
        String confirmacion = scanner.nextLine().trim().toUpperCase();
        
        if (confirmacion.equals("S") || confirmacion.equals("SI")) {
            if (gestor.eliminarProducto(codigo)) {
                System.out.println("Producto eliminado exitosamente.");
            } else {
                System.out.println("Error al eliminar producto.");
            }
        } else {
            System.out.println("Operación cancelada.");
        }
    }
    
    private void listarTodosLosProductos() {
        System.out.println("\n--- TODOS LOS PRODUCTOS ---");
        List<Producto> productos = gestor.obtenerTodosLosProductos();
        
        if (productos.isEmpty()) {
            System.out.println("No hay productos en el inventario.");
        } else {
            generadorReportes.mostrarListaProductos(productos);
        }
    }
    
    private void mostrarMenuReportes() {
        System.out.println("\n--- REPORTES ---");
        System.out.println("1. Productos con stock crítico");
        System.out.println("2. Reporte por categorías");
        System.out.println("3. Productos por rango de precio");
        System.out.print("Seleccione reporte: ");
        
        int opcion = leerOpcion();
        switch (opcion) {
            case 1:
                generadorReportes.generarReporteStockCritico(gestor.obtenerReporteStockCritico());
                break;
            case 2:
                generadorReportes.generarReportePorCategorias(gestor.getInventario().obtenerEstadisticasPorCategoria());
                break;
            case 3:
                buscarPorRangoPrecio();
                break;
            default:
                System.out.println("Opción inválida.");
        }
    }
    
    private void buscarPorRangoPrecio() {
        System.out.print("Precio mínimo: $");
        try {
            double min = Double.parseDouble(scanner.nextLine());
            System.out.print("Precio máximo: $");
            double max = Double.parseDouble(scanner.nextLine());
            
            List<Producto> productos = gestor.getInventario().buscarProductosPorRangoPrecio(min, max);
            
            if (productos.isEmpty()) {
                System.out.println("No se encontraron productos en el rango especificado.");
            } else {
                NumberFormat formato = NumberFormat.getNumberInstance(new Locale("es", "CL"));
                System.out.println("\nProductos en rango $" + formato.format((int)min) + " - $" + formato.format((int)max) + ":");
                generadorReportes.mostrarListaProductos(productos);
            }
        } catch (NumberFormatException e) {
            System.out.println("Precios inválidos.");
        }
    }
    
    private void mostrarEstadisticas() {
        NumberFormat formato = NumberFormat.getNumberInstance(new Locale("es", "CL"));
        
        System.out.println("\n--- ESTADÍSTICAS DEL INVENTARIO ---");
        System.out.println("Total de productos únicos: " + gestor.getInventario().obtenerNumeroProductos());
        System.out.println("Valor total del inventario: $" + formato.format((int)gestor.obtenerValorTotalInventario()));
        System.out.println("Productos en stock crítico: " + gestor.obtenerReporteStockCritico().size());
        
        System.out.println("\nDistribución por categorías:");
        Map<CategoriaProducto, Integer> stats = gestor.getInventario().obtenerEstadisticasPorCategoria();
        stats.forEach((categoria, cantidad) -> 
            System.out.println("  • " + categoria.getDescripcion() + ": " + cantidad + " unidades"));
    }
}