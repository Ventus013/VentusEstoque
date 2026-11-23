package estoque.ventus.VentusEstoque.product;

import estoque.ventus.VentusEstoque.exception.ProductNotFoundException;
import estoque.ventus.VentusEstoque.exception.SkuAlreadyExistsException;
import estoque.ventus.VentusEstoque.product.dto.ProductDtoCreate;
import estoque.ventus.VentusEstoque.product.dto.ProductDtoUpdate;
import estoque.ventus.VentusEstoque.product.model.Produto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    private Produto findProductByIdOrThrow(Long id) {
        Optional<Produto> existProduct = productRepository.findById(id);

        if (existProduct.isEmpty()) {
            throw new ProductNotFoundException("Produto não encontrado");
        }

        return existProduct.get();
    }

    public List<Produto> findByActiveTrue() {
        return productRepository.findByActiveTrue();
    }

    public Produto create(ProductDtoCreate dtoCreate) {

        boolean existSku = productRepository.existsBySku(dtoCreate.sku());

        if (existSku) {
            throw new SkuAlreadyExistsException("Produto já cadastrado");
        }

        Produto newProduct = new Produto(
                dtoCreate.name(),
                dtoCreate.sku(),
                dtoCreate.category(),
                dtoCreate.price()
        );

        return productRepository.save(newProduct);
    }

    public Produto update(ProductDtoUpdate dtoUpdate, Long id) {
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

        return productRepository.save(produto);

    }

    public void disable(Long id) {
        Produto produto = findProductByIdOrThrow(id);

        produto.deactivate();

        productRepository.save(produto);
    }
}
