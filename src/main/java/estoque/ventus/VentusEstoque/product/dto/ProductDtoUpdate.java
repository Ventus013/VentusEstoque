package estoque.ventus.VentusEstoque.product.dto;

import jakarta.validation.constraints.DecimalMin;

import java.math.BigDecimal;

public record ProductDtoUpdate(
        String name,

        String category,

        @DecimalMin(value = "0.00", message = "Preço deve ser maior que ZERO")
        BigDecimal price
) {}
