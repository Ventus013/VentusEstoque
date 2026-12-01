package estoque.ventus.VentusEstoque.users;

import estoque.ventus.VentusEstoque.exception.EmailAlreadyExistsException;
import estoque.ventus.VentusEstoque.exception.UserInactiveException;
import estoque.ventus.VentusEstoque.exception.UserNotFoundException;
import estoque.ventus.VentusEstoque.users.dto.UserDtoCreate;
import estoque.ventus.VentusEstoque.users.dto.UserDtoResponse;
import estoque.ventus.VentusEstoque.users.mapper.UserMapper;
import estoque.ventus.VentusEstoque.users.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserDtoResponse signup (UserDtoCreate dtoCreate) {
        boolean userExist = this.userRepository.existsByEmail(dtoCreate.email());

        if (userExist) {
            throw new EmailAlreadyExistsException("Email já cadastrado");
        }

        String passwordHash = passwordEncoder.encode(dtoCreate.password());

        User user = new User(
                dtoCreate.name(),
                dtoCreate.email(),
                passwordHash
        );

        User userResponse = this.userRepository.save(user);

        return UserMapper.toResponse(userResponse);
    }

    public Optional<User> findUserByEmail(String email) {
        return this.userRepository.findByEmail(email);
    }

    public User findActiveUserByIdOrThrow(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new  UserNotFoundException("Usuário não existe!"));

        if (!user.isActive()) {
            throw new UserInactiveException("Usuário está inativo!");
        }

        return user;

    }
}
