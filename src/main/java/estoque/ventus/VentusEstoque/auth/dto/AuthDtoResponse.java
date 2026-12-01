package estoque.ventus.VentusEstoque.auth.dto;

import estoque.ventus.VentusEstoque.users.dto.UserDtoResponse;

public record AuthDtoResponse(
        String token,

        UserDtoResponse user
) {
}
