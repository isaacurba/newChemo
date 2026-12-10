package ng.pharmacy.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({UserNotFoundException.class, MedicineNotFoundException.class, SaleNotFoundException.class})
    public ResponseEntity<String> handleNotFound(OurChemoException error) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error.getMessage());
    }

    @ExceptionHandler({InvalidPasswordException.class, UserNotLoggedInException.class})
    public ResponseEntity<String> handleUnauthorized(OurChemoException error) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error.getMessage());
    }

    @ExceptionHandler({UserExistException.class, InsufficientStockException.class})
    public ResponseEntity<String> handleConflict(OurChemoException error) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleInvalidRequest(MethodArgumentNotValidException error) {
        String message = error.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(fieldError -> fieldError.getField() + " " + fieldError.getDefaultMessage())
                .orElse("Request validation failed");
        return ResponseEntity.badRequest().body(message);
    }

    @ExceptionHandler(OurChemoException.class)
    public ResponseEntity<String> handleOurChemoException(OurChemoException error) {

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
    }
}