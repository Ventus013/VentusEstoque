package estoque.ventus.VentusEstoque.stockmovement.mapper;

import estoque.ventus.VentusEstoque.stockmovement.dto.StockMovementDtoResponse;
import estoque.ventus.VentusEstoque.stockmovement.model.StockMovement;

public class StockMovementMapper {

    public static StockMovementDtoResponse toResponse(StockMovement stockMovement) {
        return new StockMovementDtoResponse(
                stockMovement.getId(),
                stockMovement.getProduct().getId(),
                stockMovement.getProduct().getName(),
                stockMovement.getQuantity(),
                stockMovement.getType(),
                stockMovement.getCreatedAt(),
                stockMovement.getUser().getId()
        );
    }
}
