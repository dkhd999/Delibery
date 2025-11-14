/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.delibery1;


public class Restaurante {
    
    String nombre;
    String direccion;
    private Producto producto1;
    private Producto producto2;

    
    public Restaurante(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        // producto1 y producto2 inician como 'null' (vacíos)
    }
    
    
    public void agregarProducto1(Producto producto) {
        this.producto1 = producto;
        System.out.println(producto.nombre + " agregado (en espacio 1) a " + this.nombre);
    }
    
    public void agregarProducto2(Producto producto) {
        this.producto2 = producto;
        System.out.println(producto.nombre + " agregado (en espacio 2) a " + this.nombre);
    }
    
   
    public void mostrarMenu() {
        System.out.println("--- MENÚ DE " + this.nombre + " ---");
        
        // Imprimimos el producto 1
        System.out.println(this.producto1.nombre + " - $" + this.producto1.precio);
        
        // Imprimimos el producto 2
        System.out.println(this.producto2.nombre + " - $" + this.producto2.precio);
        
        System.out.println("---------------------------------");
    }
}