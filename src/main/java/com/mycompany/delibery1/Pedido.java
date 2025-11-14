/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.delibery1;

/**
 * REQ 5: Gestiona el pedido final y el pago por transferencia.
 * Esta clase NO NECESITA CAMBIOS.
 */
public class Pedido {
    
    private Cliente cliente;
    private Carrito carrito;
    private double totalAPagar;
    private boolean pagado;

    // Creamos un pedido a partir del cliente y su carrito
    public Pedido(Cliente cliente, Carrito carrito) {
        this.cliente = cliente;
        this.carrito = carrito;
        
        // Esta línea ahora llama al 'calcularTotal()' de la nueva clase Carrito
        this.totalAPagar = carrito.calcularTotal(); 
        
        this.pagado = false; // El pedido empieza sin pagar
    }
    
    /**
     * REQ 5: Simula el pago mediante transferencia.
     
     */
    public void pagarPorTransferencia(String CBU_Destino, String Banco_Destino) {
        System.out.println("--- INICIANDO PAGO ---");
        System.out.println("Cliente: " + cliente.nombre);
        System.out.println("Total a pagar: $" + this.totalAPagar);
        System.out.println("Por favor, transfiera a:");
        System.out.println("Banco: " + Banco_Destino);
        System.out.println("CBU: " + CBU_Destino);
        
        // En este ejemplo simple, asumimos que el pago siempre es exitoso
        this.pagado = true;
        
        System.out.println("¡PAGO (simulado) RECIBIDO! Tu pedido está en camino.");
        System.out.println("------------------------");
    }
}
// (Quité el '}' extra que tenías al final)