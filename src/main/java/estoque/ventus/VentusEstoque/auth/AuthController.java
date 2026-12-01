package estoque.ventus.VentusEstoque.auth;

import estoque.ventus.VentusEstoque.auth.dto.AuthDtoLogin;
import estoque.ventus.VentusEstoque.auth.dto.AuthDtoResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthDtoResponse> login (@Valid @RequestBody AuthDtoLogin dtoLogin) {
        return ResponseEntity.ok(authService.login(dtoLogin));
    }
}
