package estoque.ventus.VentusEstoque.produto.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProdutoDtoCreate (
    @NotBlank
    String name,

    @NotBlank
    @Size(max = 150)
    String sku,

    @NotBlank
    String category,

    @NotNull
    @DecimalMin("0.00")
    BigDecimal price

) {}
