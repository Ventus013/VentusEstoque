package estoque.ventus.VentusEstoque.product.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductDtoCreate(
    @NotBlank(message = "Nome é obrigatório")
    String name,

    @NotBlank(message = "Código é obrigatório")
    @Size(max = 150, message = "Deve conter no máximo 150 caracteres")
    String sku,

    @NotBlank(message = "Categoria é obrigatório")
    String category,

    @NotNull(message = "Preço é obrigatório")
    @DecimalMin(value = "0.00", message = "Preço deve ser maior que ZERO")
    BigDecimal price

) {}
