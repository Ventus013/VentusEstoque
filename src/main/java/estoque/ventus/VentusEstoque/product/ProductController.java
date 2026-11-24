package estoque.ventus.VentusEstoque.product;

import estoque.ventus.VentusEstoque.product.dto.ProductDtoCreate;
import estoque.ventus.VentusEstoque.product.dto.ProductDtoResponse;
import estoque.ventus.VentusEstoque.product.dto.ProductDtoUpdate;
import estoque.ventus.VentusEstoque.product.model.Product;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<ProductDtoResponse>> findByActiveTrue() {
        List<ProductDtoResponse> products = productService.findByActiveTrue();

        return ResponseEntity.ok(products);
    }

    @PostMapping
    public ResponseEntity<ProductDtoResponse> createProduct(
            @RequestBody @Valid ProductDtoCreate dtoCreate
    ) {
        ProductDtoResponse produto = productService.create(dtoCreate);

        return ResponseEntity.status(HttpStatus.CREATED).body(produto);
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
