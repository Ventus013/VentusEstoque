package estoque.ventus.VentusEstoque.users.model;

import estoque.ventus.VentusEstoque.exception.ProductInactiveException;
import estoque.ventus.VentusEstoque.exception.UserInactiveException;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRoles role = UserRoles.EMPLOYEE;

    @Column(nullable = false)
    private boolean active = true;

    public void deactivate() { this.active = false; }

    private void validateActive() {
        if (!this.active) {
            throw new UserInactiveException("Usuário está inativo");
        }
    }

    @CreationTimestamp
    private LocalDateTime createdAt;

    public User(
            String name,
            String email,
            String password
    ) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

}
