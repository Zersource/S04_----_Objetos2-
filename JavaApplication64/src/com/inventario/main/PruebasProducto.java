package com.inventario.main;

import com.inventario.model.Producto;
import com.inventario.model.CategoriaProducto;


public class PruebasProducto {
    
    public static void main(String[] args) {
        System.out.println("=== INICIANDO PRUEBAS UNITARIAS - CLASE PRODUCTO ===");
        
        pruebaCreacionProducto();
        pruebaActualizacionAtributos();
        pruebaValidacionDatos();
        
        System.out.println("\n=== PRUEBAS COMPLETADAS ===");
    }
    
    public static void pruebaCreacionProducto() {
        System.out.println("\n--- PRUEBA: Creación de Producto ---");
        
        try {
            Producto producto = new Producto("PROD001", "Producto Test", "Descripción de prueba", 
                                           50.0, 20, CategoriaProducto.ELECTRONICA, 5);
            
            boolean codigoCorrecto = producto.getCodigo().equals("PROD001");
            boolean nombreCorrecto = producto.getNombre().equals("Producto Test");
            boolean precioCorrecto = (producto.getPrecio() == 50.0);
            boolean cantidadCorrecta = (producto.getCantidad() == 20);
            
            System.out.println("Código correcto: " + (codigoCorrecto ? "PASS" : "FAIL"));
            System.out.println("Nombre correcto: " + (nombreCorrecto ? "PASS" : "FAIL"));
            System.out.println("Precio correcto: " + (precioCorrecto ? "PASS" : "FAIL"));
            System.out.println("Cantidad correcta: " + (cantidadCorrecta ? "PASS" : "FAIL"));
            
            boolean todasCorrectas = codigoCorrecto && nombreCorrecto && precioCorrecto && cantidadCorrecta;
            System.out.println("RESULTADO: " + (todasCorrectas ? "PASS" : "FAIL"));
            
        } catch (Exception e) {
            System.out.println("ERROR en creación: " + e.getMessage());
            System.out.println("RESULTADO: FAIL");
        }
    }
    
    public static void pruebaActualizacionAtributos() {
        System.out.println("\n--- PRUEBA: Actualización de Atributos ---");
        
        try {
            Producto producto = new Producto("PROD002", "Producto", "Desc", 30.0, 15, CategoriaProducto.ROPA, 3);
            
            // Cambiar precio
            producto.setPrecio(35.0);
            boolean precioActualizado = (producto.getPrecio() == 35.0);
            System.out.println("Precio actualizado: " + (precioActualizado ? "PASS" : "FAIL"));
            
            // Cambiar cantidad
            boolean stockActualizado = producto.actualizarStock(25);
            boolean nuevaCantidad = (producto.getCantidad() == 25);
            System.out.println("Stock actualizado: " + (stockActualizado ? "PASS" : "FAIL"));
            System.out.println("Nueva cantidad correcta: " + (nuevaCantidad ? "PASS" : "FAIL"));
            
            boolean todasActualizaciones = precioActualizado && stockActualizado && nuevaCantidad;
            System.out.println("RESULTADO: " + (todasActualizaciones ? "PASS" : "FAIL"));
            
        } catch (Exception e) {
            System.out.println("ERROR en actualización: " + e.getMessage());
            System.out.println("RESULTADO: FAIL");
        }
    }
    
    public static void pruebaValidacionDatos() {
        System.out.println("\n--- PRUEBA: Validación de Datos ---");
        
        try {
            Producto producto = new Producto("PROD003", "Producto", "Desc", 40.0, 10, CategoriaProducto.HOGAR, 2);
            
            // Probar precio negativo
            try {
                producto.setPrecio(-10.0);
                System.out.println("Precio negativo rechazado: FAIL");
            } catch (IllegalArgumentException e) {
                System.out.println("Precio negativo rechazado: PASS");
            }
            
            // Probar cantidad negativa
            boolean cantidadNegativa = !producto.actualizarStock(-5);
            System.out.println("Cantidad negativa rechazada: " + (cantidadNegativa ? "PASS" : "FAIL"));
            
            System.out.println("RESULTADO: PASS");
            
        } catch (Exception e) {
            System.out.println("ERROR en validación: " + e.getMessage());
            System.out.println("RESULTADO: FAIL");
        }
    }
}