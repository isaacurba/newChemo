package ng.pharmacy.exceptions;

public class MedicineNotFoundException extends OurChemoException {
    public MedicineNotFoundException(String message) {
        super(message);
    }
}