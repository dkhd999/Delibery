package com.mycompany.delibery1;

// (Ya no se necesita importar nada)

public class mainDelivery {

    /**
     * El método 'main' es el punto de entrada de tu aplicación.
     */
    public static void main(String[] args) {
        
        System.out.println("=== BIENVENIDO A MIDELIVERY ===");

        // --- PREPARACIÓN (Creamos productos y restaurantes) ---
        Producto hamburguesa = new Producto("Hamburguesa Clásica", 10.50);
        Producto papasFritas = new Producto("Papas Fritas", 3.00);
        Producto gaseosa = new Producto("Gaseosa", 2.00);
        Producto pizzaMuzza = new Producto("Pizza Muzzarella", 12.00);
        
        // Usamos la nueva clase Restaurante (con .agregarProducto1 y .agregarProducto2)
        Restaurante restaurante1 = new Restaurante("La Hamburguesería", "Calle Falsa 123");
        // Llenamos los 2 espacios del menú
        restaurante1.agregarProducto1(hamburguesa); 
        restaurante1.agregarProducto2(papasFritas);
        
        Restaurante restaurante2 = new Restaurante("Pizzas Rápidas", "Av. Siempre Viva 456");
        // Llenamos los 2 espacios del menú
        restaurante2.agregarProducto1(pizzaMuzza);
        restaurante2.agregarProducto2(gaseosa);

        
        // ----------------------------------------------------
        // --- YA NO HAY ARRAY DE RESTAURANTES ---
        // ----------------------------------------------------


        // --- FLUJO DEL CLIENTE ---
        
        // 1. (Req 1) Creamos un cliente
        Cliente cliente1 = new Cliente("Ana", "0991234567", "Mi Casa, Quito");

        // 2. (Req 2) El cliente se registra e inicia sesión
        cliente1.registrarse("ana@correo.com", "pass123");
        
        // Como 'iniciarSesion' ahora devuelve true/false, NECESITAMOS un 'if' aquí
        // para saber si el login fue correcto.
        boolean loginExitoso = cliente1.iniciarSesion("ana@correo.com", "pass123");
        
        // Si no hacemos esta comprobación, el programa continuará
        // incluso si el email o la contraseña son incorrectos.
        if (loginExitoso) {
            System.out.println("¡Bienvenido de nuevo, " + cliente1.nombre + "!");
        } else {
            System.out.println("Error: Email o contraseña incorrectos. Saliendo del programa.");
            // Detenemos la ejecución del 'main' si el login falla
            return; 
        }
        
        System.out.println("\n");
        
        // 3. (Req 3) El cliente ve los restaurantes disponibles
        System.out.println("=== RESTAURANTES DISPONIBLES ===");
        
        // 4. SIN 'for'. Mostramos las variables una por una.
        System.out.println("* " + restaurante1.nombre + " (en " + restaurante1.direccion + ")");
        System.out.println("* " + restaurante2.nombre + " (en " + restaurante2.direccion + ")");
        
        // El cliente decide ver el menú del primer restaurante
        restaurante1.mostrarMenu();
        
        System.out.println("\n");
        
        // 4. (Req 4) El cliente gestiona su carrito
        System.out.println("=== GESTIÓN DEL CARRITO ===");
        
        // Usamos la nueva clase Carrito (con 3 espacios fijos)
        Carrito carritoDeAna = new Carrito();
        
        // Usamos los nuevos métodos .agregarProducto1, .agregarProducto2, etc.
        carritoDeAna.agregarProducto1(hamburguesa); 
        carritoDeAna.agregarProducto2(papasFritas);
        
        // ¡IMPORTANTE!
        // La clase Carrito que hicimos tiene 3 espacios (producto1, producto2, producto3).
        // Si no llenamos los 3 espacios, 'calcularTotal()' fallará con un error.
        // Vamos a agregar la gaseosa solo para llenar el espacio 3.
        carritoDeAna.agregarProducto3(gaseosa); 
        
        carritoDeAna.mostrarItemsDelCarrito();
        System.out.println("TOTAL: $" + carritoDeAna.calcularTotal());

        // (La parte de "eliminarProducto" se borra porque la clase Carrito
        // ya no tiene ese método, pues requería 'if' y 'for' para funcionar)

        System.out.println("\n");

        // 5. El cliente paga su pedido
        System.out.println("=== PAGO DEL PEDIDO ===");
        Pedido pedidoDeAna = new Pedido(cliente1, carritoDeAna);
        
        String cbuDestino = "123456-ABC-789";
        String bancoDestino = "Banco Ficticio";
        
        pedidoDeAna.pagarPorTransferencia(cbuDestino, bancoDestino);
    }
}