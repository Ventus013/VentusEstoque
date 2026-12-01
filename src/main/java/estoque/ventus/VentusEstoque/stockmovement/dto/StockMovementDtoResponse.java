package estoque.ventus.VentusEstoque.stockmovement.dto;

import estoque.ventus.VentusEstoque.stockmovement.model.MovementType;

import java.time.LocalDateTime;

public record StockMovementDtoResponse (

        Long id,

        Long productId,

        String productName,

        Integer quantity,

        MovementType type,

        LocalDateTime createdAt,

        Long userId) {}
