package estoque.ventus.VentusEstoque.produto;

import estoque.ventus.VentusEstoque.produto.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{

    boolean existsBySku(String sku);

    List<Produto> findByActiveTrue();
}
