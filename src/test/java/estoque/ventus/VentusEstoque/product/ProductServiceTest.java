package estoque.ventus.VentusEstoque.product;

import estoque.ventus.VentusEstoque.exception.ProductNotFoundException;
import estoque.ventus.VentusEstoque.exception.SkuAlreadyExistsException;
import estoque.ventus.VentusEstoque.product.dto.ProductDtoCreate;
import estoque.ventus.VentusEstoque.product.dto.ProductDtoResponse;
import estoque.ventus.VentusEstoque.product.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private ProductDtoCreate productDtoCreate;

    @BeforeEach
    void setUp() {
        productDtoCreate = new ProductDtoCreate(
                "Martelo",
                "MTL-002",
                "Ferramentas",
                new BigDecimal("50")

        );
    }

    @Test
    @DisplayName("Teste de criação de um produto no estoque, retornando o produto criado")
    void createProduct() {

        when(productRepository.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(productRepository.existsBySku(productDtoCreate.sku())).thenReturn(false);

        ProductDtoResponse response = productService.create(productDtoCreate);

        verify(productRepository).existsBySku("MTL-002");
        verify(productRepository).save(any(Product.class));

        assertEquals(productDtoCreate.name(), response.name());
        assertEquals(productDtoCreate.sku(), response.sku());
        assertEquals(productDtoCreate.category(), response.category());
        assertEquals(productDtoCreate.price(), response.price());
        assertTrue(response.active());
        assertEquals(0, response.quantity());
    }

    @Test
    @DisplayName("Teste de SKU duplicado na criação do produto")
    void skuDuplicado() {

        when(productRepository.existsBySku("MTL-002")).thenReturn(true);

        SkuAlreadyExistsException exception = assertThrows(
                SkuAlreadyExistsException.class,
                () -> productService.create(productDtoCreate),
                "Produto já cadastrado"
        );

        verify(productRepository, never()).save(any(Product.class));
        verify(productRepository).existsBySku("MTL-002");

        assertEquals("Produto já cadastrado", exception.getMessage());
    }

    @Test
    @DisplayName("Teste de busca por id, deve retornar o produto")
    void buscaPorId() {

        Product expectedProduct = new Product(
                "Martelo",
                "MTL-001",
                "Ferramentas",
                new BigDecimal("50")
        );

        when(productRepository.findById(1L)).thenReturn(Optional.of(expectedProduct));

        Product product = productService.findProductByIdOrThrow(1L);

        verify(productRepository).findById(1L);

        assertSame(expectedProduct, product);
    }

    @Test
    @DisplayName("Teste de erro na busca, caso não exista o id, lança ProductNotFoundException")
    void idDeProdutoInexistente() {

        when(productRepository.findById(1L)).thenReturn(Optional.empty());

        ProductNotFoundException exception = assertThrows(
                ProductNotFoundException.class,
                () -> productService.findProductByIdOrThrow(1L),
                "Produto não encontrado"
        );

        verify(productRepository).findById(1L);

        assertEquals("Produto não encontrado", exception.getMessage());
    }
}