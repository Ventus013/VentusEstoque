package estoque.ventus.VentusEstoque.product;

import estoque.ventus.VentusEstoque.product.dto.ProductDtoCreate;
import estoque.ventus.VentusEstoque.product.dto.ProductDtoResponse;
import estoque.ventus.VentusEstoque.product.dto.ProductDtoUpdate;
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
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<Page<ProductDtoResponse>> findByActiveTrue(
            @RequestParam(defaultValue = "0") @PositiveOrZero int page,
            @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());

        Page<ProductDtoResponse> products = productService.findByActiveTrue(pageable);

        return ResponseEntity.ok(products);
    }

    @PostMapping
    public ResponseEntity<ProductDtoResponse> createProduct(
            @RequestBody @Valid ProductDtoCreate dtoCreate
    ) {
        ProductDtoResponse product = productService.create(dtoCreate);

        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductDtoResponse> updateProduct (
            @RequestBody @Valid ProductDtoUpdate dtoUpdate,
            @PathVariable("id") Long id
    ) {
        return ResponseEntity.ok(productService.update(dtoUpdate, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deactivate(
            @PathVariable("id") Long id
    ) {
        productService.disable(id);

       return ResponseEntity.noContent().build();
    }

}
