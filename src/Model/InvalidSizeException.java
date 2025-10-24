package Model;

/** Excepcion para tallas de ropa invalidas */
public class InvalidSizeException extends Exception {
    public InvalidSizeException(String msg) {
        super(msg);
    }
}
