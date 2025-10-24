package Model;

/**
 * Representa un producto de tipo prenda de vestir.
 */
public class ClothingProduct extends Product {
    private String size;
    /**
     * Constructor de ClothingProduct
     * @param name
     * @param price
     * @param stock
     * @param size
     * @throws InvalidProductDataException
     * @throws InvalidSizeException
     */

    public ClothingProduct(String name, double price, int stock, String size)
            throws InvalidProductDataException, InvalidSizeException {
        super(name, price, stock);
        if (!size.matches("(?i)(S|M|L|XL|XXL)")) {
            throw new InvalidSizeException("Talla no valida");
        }
        this.size = size.toUpperCase();
    }
    /**
     * Metodo que devuelve detalles del producto
     * @return detalles del producto
     */

    @Override
    public String getDetails() {
        return "Prenda de vestir - talla " + size;
    }
}

