package com.inventario.controller;

import com.inventario.model.CategoriaProducto;
import com.inventario.model.Inventario;
import com.inventario.model.Producto;
import java.util.List;


public class GestorInventario {
    private Inventario inventario;
    private ValidadorDatos validador;
    
    public GestorInventario() {
        this.inventario = new Inventario();
        this.validador = new ValidadorDatos();
    }
    
 
    public boolean agregarProducto(String codigo, String nombre, String descripcion,
                                 double precio, int cantidad, CategoriaProducto categoria, int stockMinimo) {
        try {
            if (!validador.validarCodigo(codigo) || inventario.existeProducto(codigo)) {
                return false;
            }
            
            if (!validador.validarNombre(nombre) || !validador.validarPrecio(precio) || 
                !validador.validarCantidad(cantidad)) {
                return false;
            }
            
            Producto producto = new Producto(codigo, nombre, descripcion, precio, cantidad, categoria, stockMinimo);
            return inventario.agregarProducto(producto);
            
        } catch (IllegalArgumentException e) {
            System.err.println("Error al crear producto: " + e.getMessage());
            return false;
        }
    }
   
    public List<Producto> buscarProductos(String criterio, String valor) {
        switch (criterio.toLowerCase()) {
            case "codigo":
                Producto producto = inventario.buscarProductoPorCodigo(valor);
                return producto != null ? List.of(producto) : List.of();
            case "nombre":
                return inventario.buscarProductosPorNombre(valor);
            case "categoria":
                try {
                    CategoriaProducto cat = CategoriaProducto.valueOf(valor.toUpperCase());
                    return inventario.buscarProductosPorCategoria(cat);
                } catch (IllegalArgumentException e) {
                    return List.of();
                }
            default:
                return List.of();
        }
    }
    
   
    public boolean actualizarStock(String codigo, int nuevaCantidad) {
        Producto producto = inventario.buscarProductoPorCodigo(codigo);
        if (producto != null && validador.validarCantidad(nuevaCantidad)) {
            return producto.actualizarStock(nuevaCantidad);
        }
        return false;
    }
    
 
    public boolean eliminarProducto(String codigo) {
        return inventario.eliminarProducto(codigo);
    }

    public List<Producto> obtenerReporteStockCritico() {
        return inventario.obtenerProductosStockCritico();
    }
    
   
    public List<Producto> obtenerTodosLosProductos() {
        return inventario.obtenerTodosLosProductos();
    }

    public double obtenerValorTotalInventario() {
        return inventario.calcularValorTotalInventario();
    }
    
    public Inventario getInventario() {
        return inventario;
    }
}