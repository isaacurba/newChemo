package ng.pharmacy.exceptions;

public class InsufficientStockException extends OurChemoException {
    public InsufficientStockException(String message) {
        super(message);
    }
}