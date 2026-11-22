package estoque.ventus.VentusEstoque.produto;

import estoque.ventus.VentusEstoque.produto.dto.ProdutoDtoCreate;
import estoque.ventus.VentusEstoque.produto.dto.ProdutoDtoUpdate;
import estoque.ventus.VentusEstoque.produto.model.Produto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping
    public ResponseEntity<List<Produto>> findByActiveTrue() {
        List<Produto> products = produtoService.findByActiveTrue();

        return ResponseEntity.ok(products);
    }

    @PostMapping
    public ResponseEntity<Produto> createProduct(
            @RequestBody @Valid ProdutoDtoCreate dtoCreate
    ) {
        Produto produto = produtoService.create(dtoCreate);

        return ResponseEntity.status(HttpStatus.CREATED).body(produto);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Produto> updateProduct (
            @RequestBody @Valid ProdutoDtoUpdate dtoUpdate,
            @PathVariable("id") Long id
    ) {
        return ResponseEntity.ok(produtoService.update(dtoUpdate, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deactivate(
            @PathVariable("id") Long id
    ) {
        produtoService.disable(id);

       return ResponseEntity.noContent().build();
    }

}
