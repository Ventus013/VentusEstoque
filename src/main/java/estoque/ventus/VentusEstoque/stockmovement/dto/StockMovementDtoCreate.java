package estoque.ventus.VentusEstoque.stockmovement.dto;

import estoque.ventus.VentusEstoque.stockmovement.model.MovementType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record StockMovementDtoCreate (
   @NotNull
   @Positive
   Long productId,

   @NotNull
   @Min(1)
   Integer quantity,

   @NotNull
   MovementType type

) {}
