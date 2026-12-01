package estoque.ventus.VentusEstoque.users;

import estoque.ventus.VentusEstoque.users.dto.UserDtoCreate;
import estoque.ventus.VentusEstoque.users.dto.UserDtoResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserDtoResponse> signup (@RequestBody @Valid UserDtoCreate dtoCreate) {

        UserDtoResponse user = userService.signup(dtoCreate);

        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
}
