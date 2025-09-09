package com.inventario.model;

public enum CategoriaProducto {
    ELECTRONICA("Electrónica"),
    ROPA("Ropa y Accesorios"),
    HOGAR("Hogar y Jardín"),
    DEPORTES("Deportes y Recreación"),
    LIBROS("Libros y Medios"),
    ALIMENTACION("Alimentación"),
    OTROS("Otros");
    
    private final String descripcion;
    
    CategoriaProducto(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
}