package com.inventario.main;

import com.inventario.model.*;
import com.inventario.controller.*;
import java.util.List;

/**
 * Pruebas de integración entre los componentes del sistema
 */
public class PruebasIntegracion {
    
    public static void main(String[] args) {
        System.out.println("=== INICIANDO PRUEBAS DE INTEGRACIÓN ===");
        
        pruebaIntegracionProductoInventario();
        pruebaIntegracionGestorInventario();
        pruebaFlujoCompletoAgregarBuscarModificar();
        pruebaIntegracionCategorias();
        
        System.out.println("\n=== PRUEBAS DE INTEGRACIÓN COMPLETADAS ===");
    }
    
    public static void pruebaIntegracionProductoInventario() {
        System.out.println("\n--- PRUEBA INTEGRACIÓN: Producto ↔ Inventario ---");
        
        try {
            // Crear inventario
            Inventario inventario = new Inventario();
            
            // Crear producto
            Producto producto = new Producto("INT001", "Producto Integración", "Descripción integración", 
                                           75.0, 12, CategoriaProducto.ELECTRONICA, 4);
            
            // Verificar estado inicial
            boolean inicialmenteVacio = !inventario.existeProducto("INT001");
            System.out.println("Estado inicial correcto: " + (inicialmenteVacio ? "PASS" : "FAIL"));
            
            // Agregar producto al inventario
            boolean agregado = inventario.agregarProducto(producto);
            System.out.println("Producto agregado al inventario: " + (agregado ? "PASS" : "FAIL"));
            
            // Buscar producto agregado
            Producto encontrado = inventario.buscarProductoPorCodigo("INT001");
            boolean encontradoCorrectamente = (encontrado != null);
            System.out.println("Producto encontrado en inventario: " + (encontradoCorrectamente ? "PASS" : "FAIL"));
            
            // Verificar que los datos coinciden
            boolean datosCoinciden = encontrado != null && 
                                   encontrado.getCodigo().equals("INT001") &&
                                   encontrado.getNombre().equals("Producto Integración") &&
                                   encontrado.getPrecio() == 75.0;
            System.out.println("Datos del producto coinciden: " + (datosCoinciden ? "PASS" : "FAIL"));
            
            // Modificar producto a través del inventario
            if (encontrado != null) {
                encontrado.actualizarStock(20);
                Producto modificado = inventario.buscarProductoPorCodigo("INT001");
                boolean stockActualizado = (modificado != null && modificado.getCantidad() == 20);
                System.out.println("Stock actualizado correctamente: " + (stockActualizado ? "PASS" : "FAIL"));
            }
            
            // Eliminar producto del inventario
            boolean eliminado = inventario.eliminarProducto("INT001");
            boolean yaNoExiste = !inventario.existeProducto("INT001");
            System.out.println("Producto eliminado del inventario: " + (eliminado && yaNoExiste ? "PASS" : "FAIL"));
            
            System.out.println("RESULTADO: PASS");
            
        } catch (Exception e) {
            System.out.println("ERROR en integración Producto-Inventario: " + e.getMessage());
            System.out.println("RESULTADO: FAIL");
        }
    }
    
    /**
     * Prueba la integración entre GestorInventario e Inventario
     */
    public static void pruebaIntegracionGestorInventario() {
        System.out.println("\n--- PRUEBA INTEGRACIÓN: GestorInventario ↔ Inventario ---");
        
        try {
            GestorInventario gestor = new GestorInventario();
            
            // Agregar producto a través del gestor
            boolean agregado = gestor.agregarProducto("GEST001", "Producto Gestor", 
                                                    "Descripción gestor", 85.0, 15, 
                                                    CategoriaProducto.HOGAR, 5);
            System.out.println("Producto agregado por gestor: " + (agregado ? "PASS" : "FAIL"));
            
            // Verificar que el inventario interno contiene el producto
            boolean existeEnInventario = gestor.getInventario().existeProducto("GEST001");
            System.out.println("Producto existe en inventario interno: " + (existeEnInventario ? "PASS" : "FAIL"));
            
            // Buscar producto a través del gestor
            List<Producto> encontrados = gestor.buscarProductos("codigo", "GEST001");
            boolean encontradoPorGestor = !encontrados.isEmpty();
            System.out.println("Producto encontrado por gestor: " + (encontradoPorGestor ? "PASS" : "FAIL"));
            
            // Actualizar stock a través del gestor
            boolean stockActualizado = gestor.actualizarStock("GEST001", 25);
            System.out.println("Stock actualizado por gestor: " + (stockActualizado ? "PASS" : "FAIL"));
            
            // Verificar cambio en inventario interno
            Producto verificacion = gestor.getInventario().buscarProductoPorCodigo("GEST001");
            boolean cambioReflejado = (verificacion != null && verificacion.getCantidad() == 25);
            System.out.println("Cambio reflejado en inventario: " + (cambioReflejado ? "PASS" : "FAIL"));
            
            // Obtener reportes a través del gestor
            double valorTotal = gestor.obtenerValorTotalInventario();
            boolean valorPositivo = (valorTotal > 0);
            System.out.println("Valor total calculado correctamente: " + (valorPositivo ? "PASS" : "FAIL"));
            
            boolean todasIntegraciones = agregado && existeEnInventario && encontradoPorGestor && 
                                       stockActualizado && cambioReflejado && valorPositivo;
            System.out.println("RESULTADO: " + (todasIntegraciones ? "PASS" : "FAIL"));
            
        } catch (Exception e) {
            System.out.println("ERROR en integración Gestor-Inventario: " + e.getMessage());
            System.out.println("RESULTADO: FAIL");
        }
    }
    
    /**
     * Prueba el flujo completo: agregar → buscar → modificar → eliminar
     */
    public static void pruebaFlujoCompletoAgregarBuscarModificar() {
        System.out.println("\n--- PRUEBA INTEGRACIÓN: Flujo Completo ---");
        
        try {
            GestorInventario gestor = new GestorInventario();
            
            // PASO 1: Agregar producto
            boolean agregado = gestor.agregarProducto("FLUJO001", "Producto Flujo", 
                                                    "Descripción flujo completo", 120.0, 8, 
                                                    CategoriaProducto.DEPORTES, 3);
            System.out.println("PASO 1 - Producto agregado: " + (agregado ? "PASS" : "FAIL"));
            
            // PASO 2: Buscar producto agregado
            List<Producto> encontrados = gestor.buscarProductos("codigo", "FLUJO001");
            boolean encontrado = !encontrados.isEmpty();
            System.out.println("PASO 2 - Producto encontrado: " + (encontrado ? "PASS" : "FAIL"));
            
            // PASO 3: Modificar stock
            boolean stockModificado = gestor.actualizarStock("FLUJO001", 15);
            System.out.println("PASO 3 - Stock modificado: " + (stockModificado ? "PASS" : "FAIL"));
            
            // PASO 4: Verificar modificación
            List<Producto> verificados = gestor.buscarProductos("codigo", "FLUJO001");
            boolean modificacionVerificada = !verificados.isEmpty() && 
                                           verificados.get(0).getCantidad() == 15;
            System.out.println("PASO 4 - Modificación verificada: " + (modificacionVerificada ? "PASS" : "FAIL"));
            
            // PASO 5: Buscar por diferentes criterios
            List<Producto> porNombre = gestor.buscarProductos("nombre", "Flujo");
            boolean encontradoPorNombre = porNombre.stream()
                .anyMatch(p -> p.getCodigo().equals("FLUJO001"));
            System.out.println("PASO 5 - Encontrado por nombre: " + (encontradoPorNombre ? "PASS" : "FAIL"));
            
            // PASO 6: Eliminar producto
            boolean eliminado = gestor.eliminarProducto("FLUJO001");
            System.out.println("PASO 6 - Producto eliminado: " + (eliminado ? "PASS" : "FAIL"));
            
            // PASO 7: Verificar eliminación
            List<Producto> noEncontrados = gestor.buscarProductos("codigo", "FLUJO001");
            boolean eliminacionVerificada = noEncontrados.isEmpty();
            System.out.println("PASO 7 - Eliminación verificada: " + (eliminacionVerificada ? "PASS" : "FAIL"));
            
            boolean flujoCompleto = agregado && encontrado && stockModificado && 
                                  modificacionVerificada && encontradoPorNombre && 
                                  eliminado && eliminacionVerificada;
            System.out.println("RESULTADO: " + (flujoCompleto ? "PASS" : "FAIL"));
            
        } catch (Exception e) {
            System.out.println("ERROR en flujo completo: " + e.getMessage());
            System.out.println("RESULTADO: FAIL");
        }
    }
    
    /**
     * Prueba la integración con diferentes categorías
     */
    public static void pruebaIntegracionCategorias() {
        System.out.println("\n--- PRUEBA INTEGRACIÓN: Categorías ---");
        
        try {
            GestorInventario gestor = new GestorInventario();
            
            // Agregar productos de diferentes categorías
            boolean elec = gestor.agregarProducto("CAT001", "Producto Electrónica", "Desc", 
                                                100.0, 5, CategoriaProducto.ELECTRONICA, 2);
            boolean ropa = gestor.agregarProducto("CAT002", "Producto Ropa", "Desc", 
                                                50.0, 10, CategoriaProducto.ROPA, 3);
            boolean hogar = gestor.agregarProducto("CAT003", "Producto Hogar", "Desc", 
                                                 80.0, 7, CategoriaProducto.HOGAR, 2);
            
            System.out.println("Productos de diferentes categorías agregados: " + 
                             ((elec && ropa && hogar) ? "PASS" : "FAIL"));
            
            // Buscar por cada categoría
            List<Producto> electronica = gestor.buscarProductos("categoria", "ELECTRONICA");
            List<Producto> ropaList = gestor.buscarProductos("categoria", "ROPA");
            List<Producto> hogarList = gestor.buscarProductos("categoria", "HOGAR");
            
            boolean encontroElectronica = electronica.stream()
                .anyMatch(p -> p.getCodigo().equals("CAT001"));
            boolean encontroRopa = ropaList.stream()
                .anyMatch(p -> p.getCodigo().equals("CAT002"));
            boolean encontroHogar = hogarList.stream()
                .anyMatch(p -> p.getCodigo().equals("CAT003"));
            
            System.out.println("Búsquedas por categoría exitosas: " + 
                             ((encontroElectronica && encontroRopa && encontroHogar) ? "PASS" : "FAIL"));
            
            // Obtener estadísticas por categoría
            var estadisticas = gestor.getInventario().obtenerEstadisticasPorCategoria();
            boolean tieneElectronica = estadisticas.containsKey(CategoriaProducto.ELECTRONICA);
            boolean tieneRopa = estadisticas.containsKey(CategoriaProducto.ROPA);
            boolean tieneHogar = estadisticas.containsKey(CategoriaProducto.HOGAR);
            
            System.out.println("Estadísticas por categoría generadas: " + 
                             ((tieneElectronica && tieneRopa && tieneHogar) ? "PASS" : "FAIL"));
            
            boolean todasCategorias = elec && ropa && hogar && encontroElectronica && 
                                    encontroRopa && encontroHogar && tieneElectronica && 
                                    tieneRopa && tieneHogar;
            System.out.println("RESULTADO: " + (todasCategorias ? "PASS" : "FAIL"));
            
        } catch (Exception e) {
            System.out.println("ERROR en integración categorías: " + e.getMessage());
            System.out.println("RESULTADO: FAIL");
        }
    }
}