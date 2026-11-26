package estoque.ventus.VentusEstoque.users;

import estoque.ventus.VentusEstoque.users.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);
}
