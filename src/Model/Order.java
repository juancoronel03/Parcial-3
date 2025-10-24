package Model;

/**
 * Clase que representa un pedido realizado por un cliente.
 */
public class Order {
    private Product product;
    private int quantity;
    private double total;

    /**
     * Constructor de Order
     * @param product
     * @param quantity
     * @throws InvalidProductDataException
     */

    public Order(Product product, int quantity) throws InvalidProductDataException {
        if (quantity <= 0 || quantity > product.getStock()) {
            throw new InvalidProductDataException("Cantidad invalida o sin stock suficiente");
        }
        this.product = product;
        this.quantity = quantity;
        this.total = product.getPrice() * quantity;
        product.reduceStock(quantity);
    }
    /**
     * Metodo que devuelve el total del pedido
     * @return
     */

    public double getTotal() { return total; }

    @Override
    public String toString() {
        return String.format("Pedido: %s x%d -> Total: %.2f", product.getName(), quantity, total);
    }
}
