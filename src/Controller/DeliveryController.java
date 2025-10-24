package Controller;

import java.util.*;
import Model.*;

/**
 * Controlador principal de FastDeliveryApp.
 * Gestiona los productos y los pedidos.
 */
public class DeliveryController {

    private List<Product> products = new ArrayList<>();
    private List<Order> orders = new ArrayList<>();

    public List<Product> getProducts() { return products; }

    /** Agrega un producto nuevo */
    public void addProduct(Product p) {
        products.add(p);
    }

    /** Realiza un pedido */
    public void makeOrder(Product p, int qty) throws InvalidProductDataException {
        Order o = new Order(p, qty);
        orders.add(o);
        System.out.println("Pedido registrado correctamente: " + o);
    }

    /** Muestra todos los productos */
    public void showProducts() {
        if (products.isEmpty()) System.out.println("No hay productos registrados.");
        else products.forEach(System.out::println);
    }

    /** Muestra los pedidos */
    public void showOrders() {
        if (orders.isEmpty()) System.out.println("No hay pedidos.");
        else orders.forEach(System.out::println);
    }
}

