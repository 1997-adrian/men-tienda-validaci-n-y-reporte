/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tiendaexpress1;

/**
 *
 * @author Luis Cicedo
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TiendaExpress1 {

    
    static final String[] NOMBRES_PRODUCTOS = {
        "Laptop Gamer",
        "Mouse Inalámbrico",
        "Teclado Mecánico RGB"
    };

    static final double[] PRECIOS_PRODUCTOS = {
        1200.00,
        25.50,
        89.90
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> carrito = new ArrayList<>();
        boolean salir = false;

        while (!salir) {
            mostrarMenu();
            int opcion = leerOpcion(sc);

            switch (opcion) {
                case 1:
                    agregarProducto(carrito, sc);
                    break;
                case 3:
                    if (carrito.isEmpty()) {
                        System.out.println("🛒 El carrito está vacío. Agregue productos antes de pagar.");
                    } else {
                        pagar(carrito, sc);
                    }
                    break;
                case 4:
                    salir = true;
                    System.out.println("👋 ¡Gracias por usar nuestro sistema!");
                    break;
                default:
                    System.out.println("⚠️ Opción inválida. Intente de nuevo.");
            }
        }

        sc.close();
    }

    
    static void mostrarMenu() {
        System.out.println("\n=== MENÚ ===");
        System.out.println("1. Agregar producto");
        System.out.println("3. Pagar");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }

    
    static int leerOpcion(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("❌ Entrada inválida. Ingrese un número: ");
            sc.next(); 
        }
        return sc.nextInt();
    }

    
    static void mostrarProductos() {
        System.out.println("\n=== PRODUCTOS DISPONIBLES ===");
        for (int i = 0; i < NOMBRES_PRODUCTOS.length; i++) {
            System.out.printf("%d. %s - $%.2f\n", i + 1, NOMBRES_PRODUCTOS[i], PRECIOS_PRODUCTOS[i]);
        }
        System.out.println("============================");
    }

    
    static void agregarProducto(List<Double> carrito, Scanner sc) {
        mostrarProductos();
        System.out.print("👉 Seleccione el número del producto a agregar: ");

        int seleccion = leerOpcion(sc);

        if (seleccion < 1 || seleccion > NOMBRES_PRODUCTOS.length) {
            System.out.println("❌ Producto no válido.");
            return;
        }

        double precio = PRECIOS_PRODUCTOS[seleccion - 1];
        carrito.add(precio);
        System.out.printf("✅ Agregado: %s - $%.2f\n", NOMBRES_PRODUCTOS[seleccion - 1], precio);
    }

    
    static double total(double base, double imp) {
        return base * (1 + imp / 100.0);
    }

    
    static void confirmarCompra(String correo, double total) {
        System.out.println("\n=== 🧾 REPORTE DE COMPRA ===");
        System.out.println("✉️ Correo: " + correo);
        System.out.printf("💰 Total pagado: $%.2f\n", total);
        System.out.println("✅ ¡Compra realizada con éxito!");
        System.out.println("============================\n");
    }

    
    static void pagar(List<Double> carrito, Scanner sc) {
        double subtotal = carrito.stream().mapToDouble(Double::doubleValue).sum();
        double impuesto = 15.0; 
        double totalConImpuesto = total(subtotal, impuesto);

        
        System.out.printf("\nSubtotal: $%.2f\n", subtotal);
        System.out.printf("Impuesto (%.0f%%): $%.2f\n", impuesto, subtotal * impuesto / 100.0);
        System.out.printf("TOTAL A PAGAR: $%.2f\n", totalConImpuesto);

        
        System.out.print("\n📧 Ingrese su correo para la factura: ");
        sc.nextLine(); 
        String correo = sc.nextLine().trim();

        
        if (correo.isEmpty() || !correo.contains("@")) {
            System.out.println("❌ Correo inválido. Operación cancelada.");
            return;
        }

        
        confirmarCompra(correo, totalConImpuesto);

        
        carrito.clear();
        System.out.println("🛒 Carrito vaciado.");
    }
}
