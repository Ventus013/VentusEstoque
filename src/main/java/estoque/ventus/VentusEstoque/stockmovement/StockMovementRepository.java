package estoque.ventus.VentusEstoque.stockmovement;

import estoque.ventus.VentusEstoque.stockmovement.model.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {

}
