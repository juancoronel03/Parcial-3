package Model;

/** Excepcion para productos vencidos */
public class ExpiredProductException extends Exception {
    public ExpiredProductException(String msg) {
        super(msg);
    }
}
