package com.mycompany.delibery1;

public class Cliente {

    // 1. Contador ESTÁTICO (global para todos los clientes)
    // Empezará en 1
    public static int proximoIdCliente = 1; 

    
    private int idCliente; 
    private String telefono;
    String nombre;
    private String direccion;
    private String email;
    private String password;

    // 3. Modificamos el CONSTRUCTOR
    public Cliente(String nombre, String telefono, String direccion) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
        
        // --- LÓGICA DEL ID ---
        // Asigna el ID actual del contador a ESTE cliente
        this.idCliente = proximoIdCliente; 
        
        // Incrementa el contador para el PRÓXIMO cliente que se cree
        proximoIdCliente++; 
        // --- FIN LÓGICA ID ---
    }

    // ... (El resto de tus métodos 'registrarse' e 'iniciarSesion' van aquí) ...
    
    public void registrarse(String email, String password) {
        this.email = email;
        this.password = password;
        // Ahora podemos usar el ID en el mensaje:
        System.out.println("¡" + this.nombre + " (Cliente #" + this.idCliente + ") se registró!");
    }

    public boolean iniciarSesion(String emailIngresado, String passwordIngresada) {
        boolean esEmailCorrecto = this.email.equals(emailIngresado);
        boolean esPasswordCorrecta = this.password.equals(passwordIngresada);
        return (esEmailCorrecto && esPasswordCorrecta);
    }
}