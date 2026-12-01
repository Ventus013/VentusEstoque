package estoque.ventus.VentusEstoque.stockmovement;

import estoque.ventus.VentusEstoque.exception.InvalidMovementTypeException;
import estoque.ventus.VentusEstoque.product.ProductService;
import estoque.ventus.VentusEstoque.product.model.Product;
import estoque.ventus.VentusEstoque.stockmovement.dto.StockMovementDtoCreate;
import estoque.ventus.VentusEstoque.stockmovement.dto.StockMovementDtoResponse;
import estoque.ventus.VentusEstoque.stockmovement.mapper.StockMovementMapper;
import estoque.ventus.VentusEstoque.stockmovement.model.MovementType;
import estoque.ventus.VentusEstoque.stockmovement.model.StockMovement;
import estoque.ventus.VentusEstoque.users.UserService;
import estoque.ventus.VentusEstoque.users.model.User;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StockMovementService {

    private final StockMovementRepository stockMovementRepository;
    private final ProductService productService;
    private final UserService userService;

    public StockMovementService(
            StockMovementRepository stockMovementRepository,
            ProductService productService,
            UserService userService
            ) {
        this.stockMovementRepository = stockMovementRepository;
        this.productService = productService;
        this.userService = userService;
    }

    @Transactional
    public StockMovementDtoResponse create(StockMovementDtoCreate dtoCreate, Long userId) {
        User user = this.userService.findActiveUserByIdOrThrow(userId);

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
               dtoCreate.type(),
               user
       );

       StockMovement stockMovement = stockMovementRepository.save(newStockMovement);

       return StockMovementMapper.toResponse(stockMovement);

    }

    public Page<StockMovementDtoResponse> findAll (Pageable pageable) {
        Page<StockMovement> stockMovements = this.stockMovementRepository.findAll(pageable);

        return stockMovements.map(StockMovementMapper::toResponse);
    }
}
