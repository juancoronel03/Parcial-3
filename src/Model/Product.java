package Model;

/**
 * Clase abstracta que representa un producto generico.
 * Cada producto tiene nombre, precio y cantidad disponible.
 * 
 * @author Felipe
 * @version 1.0
 */
public abstract class Product {
    protected String name;
    protected double price;
    protected int stock;
    /**
     * Constructor de Product
     * @param name
     * @param price
     * @param stock
     * @throws InvalidProductDataException
     */

    public Product(String name, double price, int stock) throws InvalidProductDataException {
        if (name == null || name.isEmpty() || price <= 0 || stock < 0) {
            throw new InvalidProductDataException("Datos del producto invalidos");
        }
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
    /**
     * Metodo que devuelve el nombre del producto
     * @return
     */

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public void reduceStock(int amount) {
        stock -= amount;
    }

    /** Metodo abstracto que calcula un mensaje especial segun el tipo de producto */
    public abstract String getDetails();

    @Override
    public String toString() {
        return String.format("%s | Precio: %.2f | Stock: %d", name, price, stock);
    }
}
