package estoque.ventus.VentusEstoque.product;

import estoque.ventus.VentusEstoque.exception.ProductNotFoundException;
import estoque.ventus.VentusEstoque.exception.SkuAlreadyExistsException;
import estoque.ventus.VentusEstoque.product.dto.ProductDtoCreate;
import estoque.ventus.VentusEstoque.product.dto.ProductDtoResponse;
import estoque.ventus.VentusEstoque.product.dto.ProductDtoUpdate;
import estoque.ventus.VentusEstoque.product.mapper.ProductMapper;
import estoque.ventus.VentusEstoque.product.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {

        this.productRepository = productRepository;
    }

    public Product findProductByIdOrThrow(Long id) {
        Optional<Product> existProduct = productRepository.findById(id);

        if (existProduct.isEmpty()) {
            throw new ProductNotFoundException("Produto não encontrado");
        }

        return existProduct.get();
    }

    public Page<ProductDtoResponse> findByActiveTrue(Pageable pageable) {
        Page<Product> products = productRepository.findByActiveTrue(pageable);

        return products.map(ProductMapper::toResponse);
    }

    public ProductDtoResponse create(ProductDtoCreate dtoCreate) {

        boolean existSku = productRepository.existsBySku(dtoCreate.sku());

        if (existSku) {
            throw new SkuAlreadyExistsException("Produto já cadastrado");
        }

        Product newProduct = new Product(
                dtoCreate.name(),
                dtoCreate.sku(),
                dtoCreate.category(),
                dtoCreate.price()
        );

        Product product = productRepository.save(newProduct);

        return ProductMapper.toResponse(product);
    }

    public ProductDtoResponse update(ProductDtoUpdate dtoUpdate, Long id) {
        Product produto = findProductByIdOrThrow(id);

        if (dtoUpdate.name() != null) {
            produto.setName(dtoUpdate.name());
        }

        if (dtoUpdate.category() != null) {
            produto.setCategory(dtoUpdate.category());
        }

        if (dtoUpdate.price() != null) {
            produto.setPrice(dtoUpdate.price());
        }

        Product product = productRepository.save(produto);

        return ProductMapper.toResponse(product);

    }

    public void disable(Long id) {
        Product product = findProductByIdOrThrow(id);

        product.deactivate();

        productRepository.save(product);
    }
}
