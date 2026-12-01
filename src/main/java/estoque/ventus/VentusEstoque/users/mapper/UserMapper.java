package estoque.ventus.VentusEstoque.users.mapper;

import estoque.ventus.VentusEstoque.users.dto.UserDtoResponse;
import estoque.ventus.VentusEstoque.users.model.User;

public class UserMapper {

    public static UserDtoResponse toResponse(User user) {
        return new UserDtoResponse(
                user.getName(),
                user.getEmail(),
                user.getRole()
        );
    }
}
