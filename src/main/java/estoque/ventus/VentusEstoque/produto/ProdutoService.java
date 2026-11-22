package estoque.ventus.VentusEstoque.produto;

import estoque.ventus.VentusEstoque.exception.ProdutoNotFoundException;
import estoque.ventus.VentusEstoque.exception.SkuAlreadyExistsException;
import estoque.ventus.VentusEstoque.produto.dto.ProdutoDtoCreate;
import estoque.ventus.VentusEstoque.produto.dto.ProdutoDtoUpdate;
import estoque.ventus.VentusEstoque.produto.model.Produto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    private Produto findProductByIdOrThrow(Long id) {
        Optional<Produto> existProduct = produtoRepository.findById(id);

        if (existProduct.isEmpty()) {
            throw new ProdutoNotFoundException("Produto não encontrado");
        }

        return existProduct.get();
    }

    public List<Produto> findByActiveTrue() {
        return produtoRepository.findByActiveTrue();
    }

    public Produto create(ProdutoDtoCreate dtoCreate) {

        boolean existSku = produtoRepository.existsBySku(dtoCreate.sku());

        if (existSku) {
            throw new SkuAlreadyExistsException("Produto já cadastrado");
        }

        Produto newProduct = new Produto(
                dtoCreate.name(),
                dtoCreate.sku(),
                dtoCreate.category(),
                dtoCreate.price()
        );

        return produtoRepository.save(newProduct);
    }

    public Produto update(ProdutoDtoUpdate dtoUpdate, Long id) {
        Produto produto = findProductByIdOrThrow(id);

        if (dtoUpdate.name() != null) {
            produto.setName(dtoUpdate.name());
        }

        if (dtoUpdate.category() != null) {
            produto.setCategory(dtoUpdate.category());
        }

        if (dtoUpdate.price() != null) {
            produto.setPrice(dtoUpdate.price());
        }

        return produtoRepository.save(produto);

    }

    public void disable(Long id) {
        Produto produto = findProductByIdOrThrow(id);

        produto.deactivate();

        produtoRepository.save(produto);
    }
}
