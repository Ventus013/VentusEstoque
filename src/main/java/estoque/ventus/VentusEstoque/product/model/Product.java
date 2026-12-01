package estoque.ventus.VentusEstoque.product.model;

import estoque.ventus.VentusEstoque.exception.ProductInactiveException;
import estoque.ventus.VentusEstoque.exception.InvalidQuantityException;
import estoque.ventus.VentusEstoque.exception.InsufficientStockException;
import estoque.ventus.VentusEstoque.exception.StockOverflowException;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private void validateNotBlank(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " deve ser um valor válido");
        }
    }

    @Column(nullable = false)
    private String name;

    private void validateName(String name) {
        validateNotBlank(name, "Nome");
    }

    public void setName(String name) {
        validateActive();
        validateName(name);
        this.name = name;
    }

    @Column(nullable = false, unique = true, length = 150)
    private String sku;

    private void validateSku(String sku) {
        validateNotBlank(sku, "Código");

        if (sku.length() > 150) {
            throw new IllegalArgumentException("Código deve conter no máximo 150 caracteres");
        }
    }

    @Column(nullable = false)
    private Integer quantity = 0;

    private static void validateStock(Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new InvalidQuantityException("Quantidade deve ser maior que ZERO!");
        }
    }

    public void addStock(Integer quantity) {
        validateActive();
        validateStock(quantity);

        if (quantity > Integer.MAX_VALUE - this.quantity) {
            throw new StockOverflowException("Limite máximo de estoque atingido!");
        }

        this.quantity += quantity;
    }

    public void removeStock(Integer quantity) {
        validateActive();
        validateStock(quantity);

        if (this.quantity < quantity) {
            throw new InsufficientStockException("Não é possivel retirar mais do que tem no estoque!");
        }

        this.quantity -= quantity;
    }

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    private void validatePrice(BigDecimal price) {
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor de preço não pode ser negativo nem nulo!");
        }
    }

    public void setPrice(BigDecimal price) {
        validateActive();
        validatePrice(price);
        this.price = price;
    }

    @Column(nullable = false)
    private String category;

    private void validateCategory(String category) {
        validateNotBlank(category, "Categoria");
    }

    public void setCategory(String category) {
        validateActive();
        validateCategory(category);
        this.category = category;
    }

    @Column(nullable = false)
    private boolean active = true;

    public void deactivate() {
        this.active = false;
    }

    private void validateActive() {
        if (!this.active) {
            throw new ProductInactiveException("Produto está inativo");
        }
    }

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public Product(String name, String sku, String category, BigDecimal price) {
        validatePrice(price);
        validateName(name);
        validateSku(sku);
        validateCategory(category);

        this.name = name;
        this.sku = sku;
        this.category = category;
        this.price = price;
    }
}
