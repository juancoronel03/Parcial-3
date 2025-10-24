package Model;

/**
 * Representa un producto tecnologico.
 */
public class TechProduct extends Product {
    private int warrantyMonths;
    /**
     * Constructor de TechProduct
     * @param name
     * @param price
     * @param stock
     * @param warrantyMonths
     * @throws InvalidProductDataException
     * @throws InvalidWarrantyException
     */

    public TechProduct(String name, double price, int stock, int warrantyMonths)
            throws InvalidProductDataException, InvalidWarrantyException {
        super(name, price, stock);
        if (warrantyMonths <= 0) {
            throw new InvalidWarrantyException("Garantia invalida");
        }
        this.warrantyMonths = warrantyMonths;
    }
    /**
     * Metodo que devuelve detalles del producto
     * @return detalles del producto
     */

    @Override
    public String getDetails() {
        return "Producto tecnologico - garantia de " + warrantyMonths + " meses";
    }
}

