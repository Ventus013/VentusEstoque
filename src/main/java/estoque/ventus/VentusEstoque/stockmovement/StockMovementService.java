package estoque.ventus.VentusEstoque.stockmovement;

import estoque.ventus.VentusEstoque.exception.InvalidMovementTypeException;
import estoque.ventus.VentusEstoque.product.ProductService;
import estoque.ventus.VentusEstoque.product.model.Product;
import estoque.ventus.VentusEstoque.stockmovement.dto.StockMovementDtoCreate;
import estoque.ventus.VentusEstoque.stockmovement.dto.StockMovementDtoResponse;
import estoque.ventus.VentusEstoque.stockmovement.mapper.StockMovementMapper;
import estoque.ventus.VentusEstoque.stockmovement.model.MovementType;
import estoque.ventus.VentusEstoque.stockmovement.model.StockMovement;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StockMovementService {

    private final StockMovementRepository stockMovementRepository;
    private final ProductService productService;

    public StockMovementService(
            StockMovementRepository stockMovementRepository,
            ProductService productService
            ) {
        this.stockMovementRepository = stockMovementRepository;
        this.productService = productService;
    }

    @Transactional
    public StockMovementDtoResponse create(StockMovementDtoCreate dtoCreate) {
        Product productExist = this.productService.findProductByIdOrThrow(dtoCreate.productId());

       if (dtoCreate.type() == MovementType.INBOUND) {
           productExist.addStock(dtoCreate.quantity());
       } else if (dtoCreate.type() == MovementType.OUTBOUND) {
           productExist.removeStock(dtoCreate.quantity());
       } else {
           throw new InvalidMovementTypeException("Tipo de movimentação inválida!");
       }

       StockMovement newStockMovement = new StockMovement(
               productExist,
               dtoCreate.quantity(),
               dtoCreate.type()
       );

       StockMovement stockMovement = stockMovementRepository.save(newStockMovement);

       return StockMovementMapper.toResponse(stockMovement);

    }
}
