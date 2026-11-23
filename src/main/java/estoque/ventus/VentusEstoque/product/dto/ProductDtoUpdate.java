package estoque.ventus.VentusEstoque.product.dto;

import jakarta.validation.constraints.DecimalMin;

import java.math.BigDecimal;

public record ProductDtoUpdate(
        String name,

        String category,

        @DecimalMin("0.00")
        BigDecimal price
) {}
