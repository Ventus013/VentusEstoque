package estoque.ventus.VentusEstoque.auth;

import estoque.ventus.VentusEstoque.auth.dto.AuthDtoLogin;
import estoque.ventus.VentusEstoque.auth.dto.AuthDtoResponse;
import estoque.ventus.VentusEstoque.exception.InvalidCredentialsException;
import estoque.ventus.VentusEstoque.exception.UserInactiveException;
import estoque.ventus.VentusEstoque.jwt.JwtService;
import estoque.ventus.VentusEstoque.users.UserService;
import estoque.ventus.VentusEstoque.users.dto.UserDtoResponse;
import estoque.ventus.VentusEstoque.users.mapper.UserMapper;
import estoque.ventus.VentusEstoque.users.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserService userService, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthDtoResponse login(AuthDtoLogin dtoLogin) {
        User userExist =
                this.userService.findUserByEmail(dtoLogin.email())
                .orElseThrow(() -> new InvalidCredentialsException("Email ou senha inválidos!"));

        boolean passwordMatches = passwordEncoder.matches(dtoLogin.password(), userExist.getPassword());

        if (!passwordMatches) {
            throw new InvalidCredentialsException("Email ou senha inválidos!");
        }

        if (!userExist.isActive()) {
            throw new UserInactiveException("Usuário inativo!");
        }

        String token = jwtService.generateToken(userExist);
        UserDtoResponse user = UserMapper.toResponse(userExist);

        return new AuthDtoResponse(
                token,
                user
        );
    }
}
