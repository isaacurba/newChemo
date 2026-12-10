package ng.pharmacy.exceptions;

public class InvalidRequestException extends OurChemoException {
    public InvalidRequestException(String message) {
        super(message);
    }
}