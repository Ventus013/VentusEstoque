package estoque.ventus.VentusEstoque.product;

import estoque.ventus.VentusEstoque.product.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Produto, Long>{

    boolean existsBySku(String sku);

    List<Produto> findByActiveTrue();
}
