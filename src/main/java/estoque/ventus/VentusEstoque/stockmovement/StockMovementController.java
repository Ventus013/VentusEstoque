package estoque.ventus.VentusEstoque.stockmovement;

import estoque.ventus.VentusEstoque.stockmovement.dto.StockMovementDtoCreate;
import estoque.ventus.VentusEstoque.stockmovement.dto.StockMovementDtoResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping
    public ResponseEntity<Page<StockMovementDtoResponse>> findAll(
            @RequestParam(defaultValue = "0") @PositiveOrZero int page,
            @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());

        Page<StockMovementDtoResponse> stockMovement = this.stockMovementService.findAll(pageable);

        return ResponseEntity.ok(stockMovement);
    }
}
