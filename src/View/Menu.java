package View;

import Controller.*;
import Model.*;
import java.time.LocalDate;
import java.util.Scanner;

/**
 * Clase que gestiona el menu principal de la aplicacion FastDeliveryApp.
 */
public class Menu {
    private DeliveryController controller = new DeliveryController();
    private Scanner sc = new Scanner(System.in);

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n===  Bienvenido a FAST DELIVERY APP ===");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Realizar pedido");
            System.out.println("4. Mostrar pedidos");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> registrarProducto();
                case 2 -> controller.showProducts();
                case 3 -> realizarPedido();
                case 4 -> controller.showOrders();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);
    }

    private void registrarProducto() {
        System.out.println("\nTipo de producto:");
        System.out.println("1. Alimenticio");
        System.out.println("2. Tecnologico");
        System.out.println("3. Prenda de vestir");
        System.out.print("Opcion: ");
        int tipo = sc.nextInt();
        sc.nextLine();

        try {
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Precio: ");
            double precio = sc.nextDouble();
            System.out.print("Stock: ");
            int stock = sc.nextInt();
            sc.nextLine();

            Product p = null;
            switch (tipo) {
                case 1 -> {
                    System.out.print("Fecha de vencimiento (YYYY-MM-DD): ");
                    LocalDate fecha = LocalDate.parse(sc.nextLine());
                    p = new FoodProduct(nombre, precio, stock, fecha);
                }
                case 2 -> {
                    System.out.print("Garantia (meses): ");
                    int g = sc.nextInt();
                    sc.nextLine();
                    p = new TechProduct(nombre, precio, stock, g);
                }
                case 3 -> {
                    System.out.print("Talla (S, M, L, XL, XXL): ");
                    String t = sc.nextLine();
                    p = new ClothingProduct(nombre, precio, stock, t);
                }
                default -> System.out.println("Tipo no valido.");
            }

            if (p != null) {
                controller.addProduct(p);
                System.out.println("Producto registrado: " + p.getDetails());
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void realizarPedido() {
        controller.showProducts();
        if (controller.getProducts().isEmpty()) return;

        System.out.print("Ingrese el indice del producto ( 0, en adelante): ");
        int index = sc.nextInt();
        System.out.print("Cantidad: ");
        int cantidad = sc.nextInt();

        try {
            controller.makeOrder(controller.getProducts().get(index), cantidad);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

