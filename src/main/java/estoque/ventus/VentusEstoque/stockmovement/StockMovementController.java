package estoque.ventus.VentusEstoque.stockmovement;

import estoque.ventus.VentusEstoque.stockmovement.dto.StockMovementDtoCreate;
import estoque.ventus.VentusEstoque.stockmovement.dto.StockMovementDtoResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/stock-movements")
public class StockMovementController {

    private final StockMovementService stockMovementService;

    public StockMovementController(StockMovementService stockMovementService) {
        this.stockMovementService = stockMovementService;
    }

    @PostMapping
    public ResponseEntity<StockMovementDtoResponse> createMovement(
            @RequestBody @Valid StockMovementDtoCreate dtoCreate,
            @AuthenticationPrincipal Jwt jwt
    ) {
        Long userId = Long.valueOf(jwt.getSubject());

        StockMovementDtoResponse movement = stockMovementService.create(dtoCreate, userId);

        return ResponseEntity.status(HttpStatus.CREATED).body(movement);
    }
}
