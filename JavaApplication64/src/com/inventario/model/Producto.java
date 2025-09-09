package com.inventario.model;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Objects;


public class Producto {
    private String codigo;
    private String nombre;
    private String descripcion;
    private double precio;
    private int cantidad;
    private CategoriaProducto categoria;
    private int stockMinimo;
    
    
    public Producto(String codigo, String nombre, String descripcion, 
                   double precio, int cantidad, CategoriaProducto categoria, int stockMinimo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
        this.stockMinimo = stockMinimo;
    }
    
    // Getters y Setters con validación
    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código no puede estar vacío");
        }
        this.codigo = codigo.trim().toUpperCase();
    }
    
    public void setPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.precio = precio;
    }
    
    public void setCantidad(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        this.cantidad = cantidad;
    }
    
    
    public boolean estaEnStockCritico() {
        return this.cantidad <= this.stockMinimo;
    }
    
    
    public boolean actualizarStock(int nuevaCantidad) {
        if (nuevaCantidad < 0) {
            return false;
        }
        this.cantidad = nuevaCantidad;
        return true;
    }
    
   
    public boolean reducirStock(int cantidadReducir) {
        if (cantidadReducir <= 0 || cantidadReducir > this.cantidad) {
            return false;
        }
        this.cantidad -= cantidadReducir;
        return true;
    }
    
    // Getters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public double getPrecio() { return precio; }
    public int getCantidad() { return cantidad; }
    public CategoriaProducto getCategoria() { return categoria; }
    public int getStockMinimo() { return stockMinimo; }
    
    // Setters adicional
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setCategoria(CategoriaProducto categoria) { this.categoria = categoria; }
    public void setStockMinimo(int stockMinimo) { this.stockMinimo = stockMinimo; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Producto producto = (Producto) obj;
        return Objects.equals(codigo, producto.codigo);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
    
    @Override
    public String toString() {
        NumberFormat formato = NumberFormat.getNumberInstance(new Locale("es", "CL"));
        String precioFormateado = "$" + formato.format((int)precio);
        
        return String.format("Código: %s | Nombre: %s | Precio: %s | Stock: %d | Categoría: %s%s",
                codigo, nombre, precioFormateado, cantidad, categoria.getDescripcion(),
                estaEnStockCritico() ? " [STOCK CRÍTICO]" : "");
    }
}