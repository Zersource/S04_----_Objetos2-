package com.inventario.model;

import java.util.*;
import java.util.stream.Collectors;


public class Inventario {
    private Map<String, Producto> productos;
    private static final int STOCK_CRITICO_DEFAULT = 5;
    
    public Inventario() {
        this.productos = new HashMap<>();
        inicializarDatosEjemplo();
    }
    
 
    public boolean agregarProducto(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser null");
        }
        
        if (productos.containsKey(producto.getCodigo())) {
            return false; // Ya existe
        }
        
        productos.put(producto.getCodigo(), producto);
        return true;
    }
    
   
    public Producto buscarProductoPorCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            return null;
        }
        return productos.get(codigo.trim().toUpperCase());
    }
    
   
    public List<Producto> buscarProductosPorNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        String nombreBusqueda = nombre.toLowerCase().trim();
        return productos.values().stream()
                .filter(p -> p.getNombre().toLowerCase().contains(nombreBusqueda))
                .collect(Collectors.toList());
    }
    
   
    public List<Producto> buscarProductosPorCategoria(CategoriaProducto categoria) {
        return productos.values().stream()
                .filter(p -> p.getCategoria() == categoria)
                .collect(Collectors.toList());
    }
    
   
     
    public List<Producto> buscarProductosPorRangoPrecio(double precioMin, double precioMax) {
        return productos.values().stream()
                .filter(p -> p.getPrecio() >= precioMin && p.getPrecio() <= precioMax)
                .collect(Collectors.toList());
    }
    
    /**
     * Elimina un producto del inventario
     */
    public boolean eliminarProducto(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            return false;
        }
        return productos.remove(codigo.trim().toUpperCase()) != null;
    }
    
    /**
     * Actualiza un producto existente
     */
    public boolean actualizarProducto(Producto producto) {
        if (producto == null || !productos.containsKey(producto.getCodigo())) {
            return false;
        }
        productos.put(producto.getCodigo(), producto);
        return true;
    }
    
    /**
     * Obtener todos los productos
     */
    public List<Producto> obtenerTodosLosProductos() {
        return new ArrayList<>(productos.values());
    }
    
    /**
     * Obtener productos con stock crítico
     */
    public List<Producto> obtenerProductosStockCritico() {
        return productos.values().stream()
                .filter(Producto::estaEnStockCritico)
                .collect(Collectors.toList());
    }
    
    /**
     * Valor total del inventario
     */
    public double calcularValorTotalInventario() {
        return productos.values().stream()
                .mapToDouble(p -> p.getPrecio() * p.getCantidad())
                .sum();
    }
    
    /**
     * Estadísticas por categoría
     */
    public Map<CategoriaProducto, Integer> obtenerEstadisticasPorCategoria() {
        return productos.values().stream()
                .collect(Collectors.groupingBy(
                    Producto::getCategoria,
                    Collectors.summingInt(Producto::getCantidad)
                ));
    }
    
    /**
     * Verifica si existe un producto
     */
    public boolean existeProducto(String codigo) {
        return productos.containsKey(codigo);
    }
    
    /**
     * Obtiene el número total de productos únicos
     */
    public int obtenerNumeroProductos() {
        return productos.size();
    }
    
    /**
     *  Datos de ejemplo con productos 
     */
    private void inicializarDatosEjemplo() {
        agregarProducto(new Producto("ROPA001", "Camisa Casual", "Camisa 100% algodón manga larga", 45000, 25, CategoriaProducto.ROPA, 10));
        agregarProducto(new Producto("ROPA002", "Pantalón Deportivo", "Pantalón deportivo con tecnología Dri-Fit", 65000, 15, CategoriaProducto.ROPA, 8));
        agregarProducto(new Producto("CALZ001", "Zapatos Formales", "Zapatos de cuero genuino para oficina", 120000, 8, CategoriaProducto.ROPA, 3));
        agregarProducto(new Producto("ELEC001", "Audífonos Bluetooth", "Audífonos inalámbricos con cancelación de ruido", 85000, 12, CategoriaProducto.ELECTRONICA, 5));
        agregarProducto(new Producto("HOGAR001", "Cafetera Express", "Cafetera automática 15 bares de presión", 150000, 6, CategoriaProducto.HOGAR, 2));
        agregarProducto(new Producto("LIBRO001", "Java Programming", "Guía completa de programación en Java", 35000, 10, CategoriaProducto.LIBROS, 4));
        agregarProducto(new Producto("DEPORTE001", "Pelota Fútbol", "Pelota profesional FIFA Quality", 28000, 20, CategoriaProducto.DEPORTES, 8));
    }
}