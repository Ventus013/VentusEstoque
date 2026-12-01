package estoque.ventus.VentusEstoque.stockmovement.model;

import estoque.ventus.VentusEstoque.exception.InvalidMovementTypeException;
import estoque.ventus.VentusEstoque.exception.InvalidQuantityException;
import estoque.ventus.VentusEstoque.product.model.Product;
import estoque.ventus.VentusEstoque.users.model.User;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity //Por que? Para o JPA identificar que isso é uma entidade
@Table(name = "stock_movements") //Por que? para apontar para o nome da tabela no banco de dados
@Getter //Para conseguirmos visualizar as entidades, pegar elas sem alterar
@NoArgsConstructor(access = AccessLevel.PROTECTED) //Por que? Gera um constructor vazio para instaciar objetos
public class StockMovement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    private void validateProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Produto é obrigatório!");
        }
    }

    @Column(nullable = false)
    private Integer quantity;

    private void validateStock(Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new InvalidQuantityException("Quantidade deve ser maior que ZERO!");
        }
    }

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MovementType type;

    private void validateType(MovementType type) {
        if (type == null) {
            throw new InvalidMovementTypeException("Tipo de movimentação deve ser válido!");
        }
    }

    @CreationTimestamp
    private LocalDateTime createdAt;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private void validateUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException(
                    "Usuário é obrigatório!"
            );
        }
    }

    public StockMovement(
            Product product,
            Integer quantity,
            MovementType type,
            User user
    ) {
        validateProduct(product);
        validateStock(quantity);
        validateType(type);
        validateUser(user);

        this.product = product;
        this.quantity = quantity;
        this.type = type;
        this.user = user;
    }

}
