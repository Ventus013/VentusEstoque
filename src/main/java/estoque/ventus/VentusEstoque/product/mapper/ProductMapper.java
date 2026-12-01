package estoque.ventus.VentusEstoque.product.mapper;

import estoque.ventus.VentusEstoque.product.dto.ProductDtoResponse;
import estoque.ventus.VentusEstoque.product.model.Product;

public class ProductMapper {

    public static ProductDtoResponse toResponse(Product product) {
        return new ProductDtoResponse(
                product.getId(),
                product.getName(),
                product.getSku(),
                product.getCategory(),
                product.getPrice(),
                product.getQuantity(),
                product.isActive(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }
}
