package com.inventario.main;

import com.inventario.view.MenuPrincipal;


public class AplicacionInventario {
    

    public static void main(String[] args) {
        System.out.println("=== INICIANDO SISTEMA DE GESTIÓN DE INVENTARIO ===");
        
        try {
            // Crear e iniciar el menú principal
            MenuPrincipal menu = new MenuPrincipal();
            menu.ejecutar();
            
        } catch (Exception e) {
            System.err.println("Error crítico en la aplicación: " + e.getMessage());
            System.err.println("La aplicación se cerrará por seguridad.");
            e.printStackTrace();
        } finally {
            System.out.println("=== APLICACIÓN FINALIZADA ===");
        }
    }
}