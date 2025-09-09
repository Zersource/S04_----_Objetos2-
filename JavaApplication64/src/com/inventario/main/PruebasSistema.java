package com.inventario.main;

import com.inventario.controller.GestorInventario;
import com.inventario.model.*;
import java.util.List;

/**
 * Pruebas de sistema completo para validar el funcionamiento integral
 */
public class PruebasSistema {
    
    public static void main(String[] args) {
        System.out.println("=== INICIANDO PRUEBAS DE SISTEMA ===");
        
        pruebaFuncionamientoGeneral();
        pruebaRendimiento();
        pruebaManejoDatos();
        pruebaGeneracionReportes();
        pruebaConsistenciaDatos();
        
        System.out.println("\n=== PRUEBAS DE SISTEMA COMPLETADAS ===");
    }
    
    /**
     * Prueba el funcionamiento general del sistema completo
     */
    public static void pruebaFuncionamientoGeneral() {
    System.out.println("\n--- PRUEBA SISTEMA: Funcionamiento General ---");
    
    try {
        GestorInventario gestor = new GestorInventario();
        
        // Escenario completo: Una tienda agregando productos
        System.out.println("Simulando operaciones de tienda chilena...");
        
        // Agregar inventario inicial con precios en pesos chilenos
        boolean prod1 = gestor.agregarProducto("CAMISA001", "Camisa Ejecutiva", 
            "Camisa formal manga larga, tela premium", 55000, 15, CategoriaProducto.ROPA, 5);
        
        boolean prod2 = gestor.agregarProducto("PANT001", "Pantalón Casual", 
            "Pantalón de gabardina stretch", 75000, 12, CategoriaProducto.ROPA, 4);
        
        boolean prod3 = gestor.agregarProducto("ZAPATO001", "Zapatos Casuales", 
            "Zapatos de cuero para uso diario", 95000, 8, CategoriaProducto.ROPA, 3);
        
        boolean prod4 = gestor.agregarProducto("ELEC001", "Smartphone", 
            "Teléfono inteligente 128GB", 450000, 6, CategoriaProducto.ELECTRONICA, 2);
        
        System.out.println("Productos agregados: " + 
            ((prod1 && prod2 && prod3 && prod4) ? "PASS" : "FAIL"));
        
        // Simular ventas (reducir stock)
        gestor.actualizarStock("CAMISA001", 12); // Vendió 3 camisas
        gestor.actualizarStock("PANT001", 8);    // Vendió 4 pantalones
        gestor.actualizarStock("ZAPATO001", 6);  // Vendió 2 pares de zapatos
        gestor.actualizarStock("ELEC001", 4);    // Vendió 2 smartphones
        
        System.out.println("Ventas simuladas: PASS");
        
        // Cliente busca productos
        List<Producto> camisas = gestor.buscarProductos("nombre", "Camisa");
        List<Producto> ropa = gestor.buscarProductos("categoria", "ROPA");
        List<Producto> zapatosPorCodigo = gestor.buscarProductos("codigo", "ZAPATO001");
        
        boolean busquedasExitosas = !camisas.isEmpty() && !ropa.isEmpty() && !zapatosPorCodigo.isEmpty();
        System.out.println("Búsquedas de clientes: " + (busquedasExitosas ? "PASS" : "FAIL"));
        
        // Gerente revisa valor total del inventario
        double valorTotal = gestor.obtenerValorTotalInventario();
        boolean valorRazonable = valorTotal > 100000; // Valor mínimo esperado en pesos chilenos
        System.out.println("Valor total del inventario (CLP $" + String.format("%,.0f", valorTotal) + "): " + 
                         (valorRazonable ? "PASS" : "FAIL"));
        
        boolean sistemaFuncional = prod1 && prod2 && prod3 && prod4 && 
                                 busquedasExitosas && valorRazonable;
        System.out.println("RESULTADO: " + (sistemaFuncional ? "PASS" : "FAIL"));
        
    } catch (Exception e) {
        System.out.println("ERROR en funcionamiento general: " + e.getMessage());
        System.out.println("RESULTADO: FAIL");
    }
}
    
    /**
     * Prueba el rendimiento del sistema con operaciones múltiples
     */
    public static void pruebaRendimiento() {
        System.out.println("\n--- PRUEBA SISTEMA: Rendimiento ---");
        
        try {
            GestorInventario gestor = new GestorInventario();
            
            // Medir tiempo de agregado masivo
            long inicioAgregar = System.currentTimeMillis();
            
            for (int i = 1; i <= 100; i++) {
                gestor.agregarProducto("PERF" + String.format("%03d", i), 
                                     "Producto Rendimiento " + i, 
                                     "Descripción del producto " + i,
                                     10.0 + (i * 0.5), 
                                     10 + (i % 20), 
                                     CategoriaProducto.values()[i % CategoriaProducto.values().length], 
                                     3);
            }
            
            long tiempoAgregar = System.currentTimeMillis() - inicioAgregar;
            boolean agregadoRapido = tiempoAgregar < 1000; // Menos de 1 segundo
            System.out.println("Agregado de 100 productos (tiempo: " + tiempoAgregar + "ms): " + 
                             (agregadoRapido ? "PASS" : "FAIL"));
            
            // Medir tiempo de búsqueda
            long inicioBusqueda = System.currentTimeMillis();
            
            for (int i = 1; i <= 50; i++) {
                gestor.buscarProductos("codigo", "PERF" + String.format("%03d", i));
                gestor.buscarProductos("nombre", "Producto Rendimiento " + i);
            }
            
            long tiempoBusqueda = System.currentTimeMillis() - inicioBusqueda;
            boolean busquedaRapida = tiempoBusqueda < 500; // Menos de 0.5 segundos
            System.out.println("100 búsquedas (tiempo: " + tiempoBusqueda + "ms): " + 
                             (busquedaRapida ? "PASS" : "FAIL"));
            
            // Verificar que todos los productos se agregaron
            List<Producto> todos = gestor.obtenerTodosLosProductos();
            boolean cantidadCorrecta = todos.size() >= 100; // Al menos los 100 + ejemplos iniciales
            System.out.println("Cantidad de productos correcta: " + (cantidadCorrecta ? "PASS" : "FAIL"));
            
            boolean rendimientoAceptable = agregadoRapido && busquedaRapida && cantidadCorrecta;
            System.out.println("RESULTADO: " + (rendimientoAceptable ? "PASS" : "FAIL"));
            
        } catch (Exception e) {
            System.out.println("ERROR en prueba de rendimiento: " + e.getMessage());
            System.out.println("RESULTADO: FAIL");
        }
    }
    
    /**
     * Prueba el manejo de datos y validaciones
     */
    public static void pruebaManejoDatos() {
        System.out.println("\n--- PRUEBA SISTEMA: Manejo de Datos ---");
        
        try {
            GestorInventario gestor = new GestorInventario();
            
            // Probar límites y casos extremos
            
            // Producto con precio muy alto
            boolean precioAlto = gestor.agregarProducto("ALTO001", "Producto Caro", "Desc", 
                                                      999999.99, 1, CategoriaProducto.OTROS, 1);
            System.out.println("Precio muy alto aceptado: " + (precioAlto ? "PASS" : "FAIL"));
            
            // Producto con cantidad muy alta
            boolean cantidadAlta = gestor.agregarProducto("CANT001", "Producto Cantidad", "Desc", 
                                                        10.0, 99999, CategoriaProducto.OTROS, 1000);
            System.out.println("Cantidad muy alta aceptada: " + (cantidadAlta ? "PASS" : "FAIL"));
            
            // Intentar datos inválidos
            boolean precioInvalido = !gestor.agregarProducto("INV001", "Producto", "Desc", 
                                                           -10.0, 5, CategoriaProducto.OTROS, 2);
            System.out.println("Precio inválido rechazado: " + (precioInvalido ? "PASS" : "FAIL"));
            
            boolean cantidadInvalida = !gestor.agregarProducto("INV002", "Producto", "Desc", 
                                                             20.0, -5, CategoriaProducto.OTROS, 2);
            System.out.println("Cantidad inválida rechazada: " + (cantidadInvalida ? "PASS" : "FAIL"));
            
            boolean codigoVacio = !gestor.agregarProducto("", "Producto", "Desc", 
                                                        15.0, 8, CategoriaProducto.OTROS, 3);
            System.out.println("Código vacío rechazado: " + (codigoVacio ? "PASS" : "FAIL"));
            
            // Probar búsquedas con datos vacíos/null
            List<Producto> busquedaVacia = gestor.buscarProductos("nombre", "");
            boolean manejaVacio = busquedaVacia != null;
            System.out.println("Búsqueda vacía manejada: " + (manejaVacio ? "PASS" : "FAIL"));
            
            boolean todasValidaciones = precioAlto && cantidadAlta && precioInvalido && 
                                      cantidadInvalida && codigoVacio && manejaVacio;
            System.out.println("RESULTADO: " + (todasValidaciones ? "PASS" : "FAIL"));
            
        } catch (Exception e) {
            System.out.println("ERROR en manejo de datos: " + e.getMessage());
            System.out.println("RESULTADO: FAIL");
        }
    }
    
    /**
     * Prueba la generación de reportes del sistema
     */
    public static void pruebaGeneracionReportes() {
        System.out.println("\n--- PRUEBA SISTEMA: Generación de Reportes ---");
        
        try {
            GestorInventario gestor = new GestorInventario();
            
            // Agregar productos para reportes
            gestor.agregarProducto("REP001", "Producto Normal", "Desc", 60.0, 10, 
                                 CategoriaProducto.LIBROS, 3); // Normal
            gestor.agregarProducto("REP002", "Producto Crítico", "Desc", 40.0, 2, 
                                 CategoriaProducto.ALIMENTACION, 5); // Crítico
            gestor.agregarProducto("REP003", "Producto Electrónica", "Desc", 80.0, 15, 
                                 CategoriaProducto.ELECTRONICA, 5); // Normal
            
            // Reporte de stock crítico
            List<Producto> stockCritico = gestor.obtenerReporteStockCritico();
            boolean tieneStockCritico = stockCritico.stream()
                .anyMatch(p -> p.getCodigo().equals("REP002"));
            System.out.println("Reporte stock crítico generado: " + (tieneStockCritico ? "PASS" : "FAIL"));
            
            // Reporte de todos los productos
            List<Producto> todos = gestor.obtenerTodosLosProductos();
            boolean reporteCompleto = todos.size() >= 3; // Al menos los 3 + ejemplos
            System.out.println("Reporte completo generado: " + (reporteCompleto ? "PASS" : "FAIL"));
            
            // Cálculo de valor total
            double valorTotal = gestor.obtenerValorTotalInventario();
            double valorMinimo = (60.0 * 10) + (40.0 * 2) + (80.0 * 15); // 600 + 80 + 1200 = 1880
            boolean valorCorrecto = valorTotal >= valorMinimo;
            System.out.println("Valor total calculado: " + (valorCorrecto ? "PASS" : "FAIL"));
            
            // Estadísticas por categoría
            var estadisticas = gestor.getInventario().obtenerEstadisticasPorCategoria();
            boolean tieneEstadisticas = estadisticas.size() >= 3;
            System.out.println("Estadísticas por categoría: " + (tieneEstadisticas ? "PASS" : "FAIL"));
            
            // Búsquedas por rango de precio
            List<Producto> rangoPrecios = gestor.getInventario().buscarProductosPorRangoPrecio(50.0, 100.0);
            boolean busquedaRango = rangoPrecios.size() >= 2; // REP001 y REP003
            System.out.println("Búsqueda por rango de precios: " + (busquedaRango ? "PASS" : "FAIL"));
            
            boolean todosReportes = tieneStockCritico && reporteCompleto && valorCorrecto && 
                                  tieneEstadisticas && busquedaRango;
            System.out.println("RESULTADO: " + (todosReportes ? "PASS" : "FAIL"));
            
        } catch (Exception e) {
            System.out.println("ERROR en generación de reportes: " + e.getMessage());
            System.out.println("RESULTADO: FAIL");
        }
    }
    
    /**
     * Prueba la consistencia de datos en el sistema
     */
    public static void pruebaConsistenciaDatos() {
        System.out.println("\n--- PRUEBA SISTEMA: Consistencia de Datos ---");
        
        try {
            GestorInventario gestor = new GestorInventario();
            
            // Agregar productos y realizar operaciones
            gestor.agregarProducto("CONS001", "Producto Consistencia", "Desc", 50.0, 20, 
                                 CategoriaProducto.HOGAR, 5);
            
            // Verificar consistencia después de múltiples operaciones
            
            // Operación 1: Actualizar stock
            gestor.actualizarStock("CONS001", 15);
            Producto producto1 = gestor.getInventario().buscarProductoPorCodigo("CONS001");
            boolean stock1Correcto = (producto1 != null && producto1.getCantidad() == 15);
            System.out.println("Consistencia después de actualización 1: " + (stock1Correcto ? "PASS" : "FAIL"));
            
            // Operación 2: Otra actualización
            gestor.actualizarStock("CONS001", 8);
            Producto producto2 = gestor.getInventario().buscarProductoPorCodigo("CONS001");
            boolean stock2Correcto = (producto2 != null && producto2.getCantidad() == 8);
            System.out.println("Consistencia después de actualización 2: " + (stock2Correcto ? "PASS" : "FAIL"));
            
            // Verificar que las búsquedas devuelven datos consistentes
            List<Producto> porCodigo = gestor.buscarProductos("codigo", "CONS001");
            List<Producto> porNombre = gestor.buscarProductos("nombre", "Consistencia");
            
            boolean busquedaConsistente = !porCodigo.isEmpty() && !porNombre.isEmpty() &&
                porCodigo.get(0).getCantidad() == porNombre.get(0).getCantidad();
            System.out.println("Búsquedas consistentes: " + (busquedaConsistente ? "PASS" : "FAIL"));
            
            // Verificar que los reportes reflejan los cambios
            List<Producto> todos = gestor.obtenerTodosLosProductos();
            boolean reporteConsistente = todos.stream()
                .anyMatch(p -> p.getCodigo().equals("CONS001") && p.getCantidad() == 8);
            System.out.println("Reportes consistentes: " + (reporteConsistente ? "PASS" : "FAIL"));
            
            // Verificar valor total actualizado
            double valorAntes = gestor.obtenerValorTotalInventario();
            gestor.actualizarStock("CONS001", 10);
            double valorDespues = gestor.obtenerValorTotalInventario();
            boolean valorActualizado = (valorDespues != valorAntes);
            System.out.println("Valor total actualizado: " + (valorActualizado ? "PASS" : "FAIL"));
            
            boolean todaConsistencia = stock1Correcto && stock2Correcto && busquedaConsistente && 
                                     reporteConsistente && valorActualizado;
            System.out.println("RESULTADO: " + (todaConsistencia ? "PASS" : "FAIL"));
            
        } catch (Exception e) {
            System.out.println("ERROR en consistencia de datos: " + e.getMessage());
            System.out.println("RESULTADO: FAIL");
        }
    }
}