package Model;

/** Excepcion para datos invalidos de un producto */
public class InvalidProductDataException extends Exception {
    public InvalidProductDataException(String msg) {
        super(msg);
    }
}
