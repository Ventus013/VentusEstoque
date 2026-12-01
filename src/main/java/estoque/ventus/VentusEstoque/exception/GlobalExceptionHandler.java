package estoque.ventus.VentusEstoque.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private ResponseEntity<ErrorResponse> buildErrorResponse (HttpStatus status, String message) {
        ErrorResponse error = new ErrorResponse(
                status.value(),
                status.getReasonPhrase(),
                message,
                LocalDateTime.now()
        );

        return ResponseEntity.status(status).body(error);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleProductNotFound(
            ProductNotFoundException exception
    ) {

        return this.buildErrorResponse(HttpStatus.NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(ProductInactiveException.class)
    public ResponseEntity<ErrorResponse> handlerProductInactiveException(
            ProductInactiveException exception
    ) {
        return this.buildErrorResponse(HttpStatus.CONFLICT, exception.getMessage());
    }

    @ExceptionHandler(SkuAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handlerSkuAlreadyExistsException (
            SkuAlreadyExistsException exception
    ) {
       return this.buildErrorResponse(HttpStatus.CONFLICT, exception.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse>  handlerMethodArgumentNotValidException(
            MethodArgumentNotValidException exception
    ){

        List<FieldError> errors = exception.getBindingResult().getFieldErrors();

        List<String> messages = new ArrayList<>();

        for (FieldError error : errors) {
            messages.add(error.getField() + ": " + error.getDefaultMessage());
        }

        String message = String.join(" ; ", messages);

        return this.buildErrorResponse(HttpStatus.BAD_REQUEST, message);
    }

    @ExceptionHandler(InvalidQuantityException.class)
    public ResponseEntity<ErrorResponse> handlerInvalidQuantityException(
            InvalidQuantityException exception
    ) {
        return this.buildErrorResponse(HttpStatus.BAD_REQUEST, exception.getMessage());
    }

    @ExceptionHandler(StockOverflowException.class)
    public ResponseEntity<ErrorResponse> handlerStockOverflowException(
            StockOverflowException exception
    ) {
        return this.buildErrorResponse(HttpStatus.CONFLICT, exception.getMessage());
    }

    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<ErrorResponse> handlerInsufficientStockException(
            InsufficientStockException exception
    ) {
        return this.buildErrorResponse(HttpStatus.CONFLICT, exception.getMessage());
    }

    @ExceptionHandler(InvalidMovementTypeException.class)
    public ResponseEntity<ErrorResponse> handlerInvalidMovementTypeException(
            InvalidMovementTypeException exception
    ) {
        return this.buildErrorResponse(HttpStatus.BAD_REQUEST, exception.getMessage());
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handlerEmailAlreadyExistsException(
            EmailAlreadyExistsException exception
    ) {
        return this.buildErrorResponse(HttpStatus.CONFLICT, exception.getMessage());
    }

    @ExceptionHandler(UserInactiveException.class)
    public ResponseEntity<ErrorResponse> handlerUserInactiveException(
            UserInactiveException exception
    ) {
        return this.buildErrorResponse(HttpStatus.FORBIDDEN, exception.getMessage());
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ErrorResponse> handlerInvalidCredentialsException(
            InvalidCredentialsException exception
    ) {
        return this.buildErrorResponse(HttpStatus.UNAUTHORIZED, exception.getMessage());
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handlerUserNotExistException(
            UserNotFoundException exception
    ) {
        return this.buildErrorResponse(HttpStatus.NOT_FOUND, exception.getMessage());
    }
}
