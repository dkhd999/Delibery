package com.mycompany.delibery1;

/**
 * REQ 4: Carrito de compras.
 * VERSIÓN SIN ARRAY, SIN IF, SIN FOR.
 */
public class Carrito {
    
    // 1. Usamos variables fijas en lugar de un array
    // Este carrito solo puede tener 3 productos máximo.
    private Producto producto1;
    private Producto producto2;
    private Producto producto3;

    public Carrito() {
        // Los productos empiezan vacíos (null)
    }
    
    // 2. Métodos específicos para agregar
    public void agregarProducto1(Producto p) {
        this.producto1 = p;
        System.out.println(p.nombre + " (espacio 1) agregado al carrito.");
    }
    
    public void agregarProducto2(Producto p) {
        this.producto2 = p;
        System.out.println(p.nombre + " (espacio 2) agregado al carrito.");
    }
    
    public void agregarProducto3(Producto p) {
        this.producto3 = p;
        System.out.println(p.nombre + " (espacio 3) agregado al carrito.");
    }
    
    /**
     * 3. Calcular total SIN 'for'.
     * Sumamos manualmente las variables.
     */
    public double calcularTotal() {
        // Sumamos el precio de los 3 productos
        // ¡CUIDADO! Esto fallará si un producto es 'null' (ver advertencia)
        double total = 0;
        total = total + this.producto1.precio;
        total = total + this.producto2.precio;
        total = total + this.producto3.precio;
        
        return total;
    }
    
    /**
     * 4. Mostrar items SIN 'for'.
     */
    public void mostrarItemsDelCarrito() {
        System.out.println("--- TU CARRITO ---");
        System.out.println(this.producto1.nombre + " - $" + this.producto1.precio);
        System.out.println(this.producto2.nombre + " - $" + this.producto2.precio);
        System.out.println(this.producto3.nombre + " - $" + this.producto3.precio);
        System.out.println("------------------");
    }
}