package estoque.ventus.VentusEstoque.users.dto;

import estoque.ventus.VentusEstoque.users.model.UserRoles;

public record UserDtoResponse (
    String name,

    String email,

    UserRoles role
) {

}
