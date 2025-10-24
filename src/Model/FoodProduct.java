package Model;

import java.time.LocalDate;

/**
 * Representa un producto de tipo alimenticio.
 */
public class FoodProduct extends Product {
    private LocalDate expirationDate;

    /**
     * Constructor de FoodProduct
     * @param name
     * @param price
     * @param stock
     * @param expirationDate
     * @throws InvalidProductDataException
     * @throws ExpiredProductException
     */

    public FoodProduct(String name, double price, int stock, LocalDate expirationDate)
            throws InvalidProductDataException, ExpiredProductException {
        super(name, price, stock);
        if (expirationDate.isBefore(LocalDate.now())) {
            throw new ExpiredProductException("El producto esta vencido");
        }
        this.expirationDate = expirationDate;
    }
    /**
     * Metodo que devuelve detalles del producto
     * @return detalles del producto
     */

    @Override
    public String getDetails() {
        return "Producto alimenticio - vence el " + expirationDate;
    }
}

