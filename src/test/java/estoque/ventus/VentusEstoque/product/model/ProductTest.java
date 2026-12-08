package estoque.ventus.VentusEstoque.product.model;

import estoque.ventus.VentusEstoque.exception.InsufficientStockException;
import estoque.ventus.VentusEstoque.exception.InvalidQuantityException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product(
                "Martelo 10",
                "MTL-001",
                "Ferramentas",
                new BigDecimal("50")
        );}


    @Test
    void adicionarStock() {
        product.addStock(10);

        assertEquals(10, product.getQuantity());
    }

    @Test
    void adicionarQuantidadeNegativa() {
        InvalidQuantityException exception = assertThrows(InvalidQuantityException.class, () -> product.addStock(-10), "Deveria ter lançado InvalidQuantityException");

        assertEquals("Quantidade deve ser maior que ZERO!", exception.getMessage());
    }

    @Test
    void removerStock() {
        product.addStock(10);
        product.removeStock(4);

        assertEquals(6, product.getQuantity());

    }

    @Test
    void removerQuantidadeMaiorQueOEstoque() {
        InsufficientStockException exception = assertThrows(InsufficientStockException.class, () -> product.removeStock(10), "Deveria ter lançado InsufficientStockException");

        assertEquals("Não é possivel retirar mais do que tem no estoque!", exception.getMessage());

    }

    @Test
    void deactivate() {
        product.deactivate();

        assertFalse(product.isActive());

    }
}