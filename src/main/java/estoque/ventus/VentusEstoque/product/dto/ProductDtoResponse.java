package estoque.ventus.VentusEstoque.product.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductDtoResponse (
    Long id,

    String name,

    String sku,

    String category,

    BigDecimal price,

    Integer quantity,

    boolean active,

    LocalDateTime createdAt,

    LocalDateTime updateAt
) {}
