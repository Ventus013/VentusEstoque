package estoque.ventus.VentusEstoque.stockmovement.dto;

import estoque.ventus.VentusEstoque.stockmovement.model.MovementType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record StockMovementDtoCreate (
   @NotNull(message = "Produto é obrigatório")
   @Positive(message = "Produto deve ter um identificador válido")
   Long productId,

   @NotNull(message = "Quantidade é obrigatório")
   @Min(value = 1, message = "Quantidade deve ser maior que ZERO")
   Integer quantity,

   @NotNull(message = "Tipo é obrigatório")
   MovementType type

) {}
