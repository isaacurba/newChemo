package ng.pharmacy.exceptions;

public class UserNotLoggedInException extends OurChemoException {
    public UserNotLoggedInException(String message) {
        super(message);
    }
}
