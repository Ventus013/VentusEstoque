package estoque.ventus.VentusEstoque.exception;

public class InvalidMovementTypeException extends RuntimeException{

    public InvalidMovementTypeException(String message) {
        super(message);
    }
}
