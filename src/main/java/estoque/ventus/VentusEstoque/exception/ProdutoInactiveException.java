package estoque.ventus.VentusEstoque.exception;

public class ProdutoInactiveException extends RuntimeException{

    public ProdutoInactiveException(String message) {
        super(message);
    }
}
