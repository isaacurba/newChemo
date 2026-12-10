package ng.pharmacy.exceptions;

public class UserNotFoundException extends OurChemoException {
    public UserNotFoundException(String message) {
        super(message);
    }
}
