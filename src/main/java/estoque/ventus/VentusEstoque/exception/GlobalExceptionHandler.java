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

    @ExceptionHandler(ProdutoNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleProductNotFound(
            ProdutoNotFoundException exception
    ) {

        return this.buildErrorResponse(HttpStatus.NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(ProdutoInactiveException.class)
    public ResponseEntity<ErrorResponse> handlerProdutoInactiveException(
            ProdutoInactiveException exception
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

        return buildErrorResponse(HttpStatus.BAD_REQUEST, message);
    }
}
