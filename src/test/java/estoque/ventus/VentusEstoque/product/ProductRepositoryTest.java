package estoque.ventus.VentusEstoque.product;

import estoque.ventus.VentusEstoque.product.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@Testcontainers
class ProductRepositoryTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres =
            new PostgreSQLContainer("postgres:17-alpine");

    @Autowired
    private ProductRepository repository;

    @Test
    void existsBySku() {

        Product product = new Product(
                "Martelo 30",
                "MTL-002",
                "Ferramentas",
                new BigDecimal("50")
        );

        repository.save(product);

        boolean exists = repository.existsBySku(product.getSku());

        assertTrue(exists);
    }

    @Test
    void notExistBySku() {

        boolean exists = repository.existsBySku("FALSO");

        assertFalse(exists);
    }

    @Test
    void findByActiveTrue() {
        Product product1 = new Product(
                "Martelo 10",
                "MTL-001",
                "Ferramentas",
                new BigDecimal("50")
        );

        Product product2 = new Product(
                "Martelo 20",
                "MTL-002",
                "Ferramentas",
                new BigDecimal("100")
        );

        Product product3 = new Product(
                "Martelo 30",
                "MTL-003",
                "Ferramentas",
                new BigDecimal("150")
        );

        repository.save(product1);
        repository.save(product2);
        repository.save(product3);

        Pageable pageable = PageRequest.of(0, 15, Sort.by("createdAt").descending());

        product2.deactivate();

        Page<Product> products = repository.findByActiveTrue(pageable);

        assertEquals(2, products.getTotalElements());
        assertTrue((products.getContent()).contains(product1));
        assertTrue((products.getContent()).contains(product3));
    }
}