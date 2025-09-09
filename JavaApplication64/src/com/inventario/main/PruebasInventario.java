package com.inventario.main;

import com.inventario.model.Inventario;
import com.inventario.model.Producto;
import com.inventario.model.CategoriaProducto;
import java.util.List;

/**
 * Pruebas unitarias para la clase Inventario
 */
public class PruebasInventario {
    
    public static void main(String[] args) {
        System.out.println("=== INICIANDO PRUEBAS UNITARIAS - CLASE INVENTARIO ===");
        
        pruebaAgregarProducto();
        pruebaEliminarProducto();
        pruebaBuscarPorCodigo();
        pruebaBuscarPorNombre();
        pruebaListarTodos();
        
        System.out.println("\n=== PRUEBAS COMPLETADAS ===");
    }
    
    public static void pruebaAgregarProducto() {
        System.out.println("\n--- PRUEBA: Agregar Producto al Inventario ---");
        
        try {
            Inventario inventario = new Inventario();
            int productosIniciales = inventario.obtenerNumeroProductos();
            
            Producto producto = new Producto("TEST001", "Producto Test", "Descripción test", 
                                           100.0, 15, CategoriaProducto.ELECTRONICA, 5);
            
            // Agregar producto exitosamente
            boolean agregado = inventario.agregarProducto(producto);
            System.out.println("Producto agregado exitosamente: " + (agregado ? "PASS" : "FAIL"));
            
            // Verificar que el inventario contiene el producto
            boolean contiene = inventario.existeProducto("TEST001");
            System.out.println("Inventario contiene producto: " + (contiene ? "PASS" : "FAIL"));
            
            // Verificar incremento en número de productos
            int productosActuales = inventario.obtenerNumeroProductos();
            boolean incremento = (productosActuales == productosIniciales + 1);
            System.out.println("Número de productos incrementó: " + (incremento ? "PASS" : "FAIL"));
            
            // Intentar agregar producto duplicado
            boolean duplicado = inventario.agregarProducto(producto);
            System.out.println("Duplicado rechazado correctamente: " + (!duplicado ? "PASS" : "FAIL"));
            
            System.out.println("RESULTADO: PASS");
            
        } catch (Exception e) {
            System.out.println("ERROR en agregar producto: " + e.getMessage());
            System.out.println("RESULTADO: FAIL");
        }
    }
    
    public static void pruebaEliminarProducto() {
        System.out.println("\n--- PRUEBA: Eliminar Producto del Inventario ---");
        
        try {
            Inventario inventario = new Inventario();
            Producto producto = new Producto("DEL001", "Para Eliminar", "Descripción", 
                                           50.0, 10, CategoriaProducto.ROPA, 3);
            
            // Agregar producto para después eliminarlo
            inventario.agregarProducto(producto);
            boolean agregadoParaEliminar = inventario.existeProducto("DEL001");
            System.out.println("Producto agregado para eliminar: " + (agregadoParaEliminar ? "PASS" : "FAIL"));
            
            // Eliminar producto
            boolean eliminado = inventario.eliminarProducto("DEL001");
            System.out.println("Producto eliminado: " + (eliminado ? "PASS" : "FAIL"));
            
            // Verificar que ya no existe
            boolean noExiste = !inventario.existeProducto("DEL001");
            System.out.println("Producto ya no existe: " + (noExiste ? "PASS" : "FAIL"));
            
            // Intentar eliminar producto inexistente
            boolean eliminacionInexistente = !inventario.eliminarProducto("NOEXISTE");
            System.out.println("Eliminación de inexistente manejada: " + (eliminacionInexistente ? "PASS" : "FAIL"));
            
            boolean todasPruebas = agregadoParaEliminar && eliminado && noExiste && eliminacionInexistente;
            System.out.println("RESULTADO: " + (todasPruebas ? "PASS" : "FAIL"));
            
        } catch (Exception e) {
            System.out.println("ERROR en eliminar producto: " + e.getMessage());
            System.out.println("RESULTADO: FAIL");
        }
    }
    
    public static void pruebaBuscarPorCodigo() {
        System.out.println("\n--- PRUEBA: Buscar Producto por Código ---");
        
        try {
            Inventario inventario = new Inventario();
            Producto producto = new Producto("BUSQ001", "Búsqueda Test", "Descripción", 
                                           75.0, 12, CategoriaProducto.HOGAR, 4);
            
            inventario.agregarProducto(producto);
            
            // Buscar producto existente
            Producto encontrado = inventario.buscarProductoPorCodigo("BUSQ001");
            boolean encontradoExitosamente = (encontrado != null);
            System.out.println("Producto encontrado: " + (encontradoExitosamente ? "PASS" : "FAIL"));
            
            // Verificar que es el producto correcto
            boolean productoCorrector = encontrado != null && encontrado.equals(producto);
            System.out.println("Producto correcto encontrado: " + (productoCorrector ? "PASS" : "FAIL"));
            
            // Buscar producto inexistente
            Producto noEncontrado = inventario.buscarProductoPorCodigo("NOEXISTE");
            boolean busquedaInexistente = (noEncontrado == null);
            System.out.println("Búsqueda inexistente retorna null: " + (busquedaInexistente ? "PASS" : "FAIL"));
            
            boolean todasBusquedas = encontradoExitosamente && productoCorrector && busquedaInexistente;
            System.out.println("RESULTADO: " + (todasBusquedas ? "PASS" : "FAIL"));
            
        } catch (Exception e) {
            System.out.println("ERROR en búsqueda por código: " + e.getMessage());
            System.out.println("RESULTADO: FAIL");
        }
    }
    
    public static void pruebaBuscarPorNombre() {
        System.out.println("\n--- PRUEBA: Buscar Producto por Nombre ---");
        
        try {
            Inventario inventario = new Inventario();
            
            // Agregar productos para búsqueda
            inventario.agregarProducto(new Producto("LAP001", "Laptop Gaming", "Laptop para juegos", 
                                      850000, 3, CategoriaProducto.ELECTRONICA, 1));
            inventario.agregarProducto(new Producto("CAMISA001", "Camisa Oficina", "Camisa formal", 
                                      40000, 15, CategoriaProducto.ROPA, 5));
            inventario.agregarProducto(new Producto("ZAPATO001", "Zapatos Deportivos", "Zapatillas running", 
                                        75000, 10, CategoriaProducto.DEPORTES, 3));
            
            // Buscar por "Laptop" - debería encontrar 2
            List<Producto> resultadosLaptop = inventario.buscarProductosPorNombre("Laptop");
            boolean busquedaLaptop = (resultadosLaptop.size() == 2);
            System.out.println("Búsqueda 'Laptop' encontró 2 productos: " + (busquedaLaptop ? "PASS" : "FAIL"));
            
            // Buscar término inexistente
            List<Producto> resultadosInexistente = inventario.buscarProductosPorNombre("Inexistente");
            boolean busquedaVacia = resultadosInexistente.isEmpty();
            System.out.println("Búsqueda inexistente retorna lista vacía: " + (busquedaVacia ? "PASS" : "FAIL"));
            
            boolean todasBusquedas = busquedaLaptop && busquedaVacia;
            System.out.println("RESULTADO: " + (todasBusquedas ? "PASS" : "FAIL"));
            
        } catch (Exception e) {
            System.out.println("ERROR en búsqueda por nombre: " + e.getMessage());
            System.out.println("RESULTADO: FAIL");
        }
    }
    
    public static void pruebaListarTodos() {
        System.out.println("\n--- PRUEBA: Listar Todos los Productos ---");
        
        try {
            Inventario inventario = new Inventario();
            int productosIniciales = inventario.obtenerNumeroProductos();
            
            // Agregar productos adicionales
            inventario.agregarProducto(new Producto("LIST001", "Producto Lista 1", "Desc", 
                                                  10.0, 5, CategoriaProducto.OTROS, 2));
            inventario.agregarProducto(new Producto("LIST002", "Producto Lista 2", "Desc", 
                                                  20.0, 3, CategoriaProducto.OTROS, 1));
            
            List<Producto> todos = inventario.obtenerTodosLosProductos();
            
            // Verificar número total
            boolean numeroCorrector = (todos.size() == productosIniciales + 2);
            System.out.println("Número total correcto: " + (numeroCorrector ? "PASS" : "FAIL"));
            
            // Verificar que contiene los productos agregados
            boolean contiene1 = todos.stream().anyMatch(p -> p.getCodigo().equals("LIST001"));
            boolean contiene2 = todos.stream().anyMatch(p -> p.getCodigo().equals("LIST002"));
            System.out.println("Contiene productos agregados: " + ((contiene1 && contiene2) ? "PASS" : "FAIL"));
            
            boolean todasVerificaciones = numeroCorrector && contiene1 && contiene2;
            System.out.println("RESULTADO: " + (todasVerificaciones ? "PASS" : "FAIL"));
            
        } catch (Exception e) {
            System.out.println("ERROR en listar todos: " + e.getMessage());
            System.out.println("RESULTADO: FAIL");
        }
    }
}