package com.inventario.controller;


public class ValidadorDatos {
    
    public boolean validarCodigo(String codigo) {
        return codigo != null && !codigo.trim().isEmpty() && codigo.length() <= 10;
    }
    
    public boolean validarNombre(String nombre) {
        return nombre != null && !nombre.trim().isEmpty() && nombre.length() <= 100;
    }
    
    public boolean validarPrecio(double precio) {
        return precio >= 0 && precio <= 999999.99;
    }
    
    public boolean validarCantidad(int cantidad) {
        return cantidad >= 0 && cantidad <= 99999;
    }
    
    public boolean validarDescripcion(String descripcion) {
        return descripcion == null || descripcion.length() <= 255;
    }
}