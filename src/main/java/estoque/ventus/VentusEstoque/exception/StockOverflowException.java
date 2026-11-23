package estoque.ventus.VentusEstoque.exception;

public class StockOverflowException extends RuntimeException {

    public StockOverflowException(String message){
        super(message);
    }
}
