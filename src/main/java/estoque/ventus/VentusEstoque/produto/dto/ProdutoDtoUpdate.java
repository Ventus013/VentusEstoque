package estoque.ventus.VentusEstoque.produto.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;

import java.math.BigDecimal;

public record ProdutoDtoUpdate (
        String name,

        String category,

        @DecimalMin("0.00")
        BigDecimal price
) {}
