package com.cobranca.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegistroUsuarioDTO {

    @NotBlank(message = "Login é obrigatório")
    @Size(min = 3, max = 50, message = "Login deve ter entre 3 e 50 caracteres")
    @Pattern(regexp = "[A-Za-z0-9._@-]+", message = "Login aceita apenas letras, números e . _ @ -")
    private String login;

    @NotBlank(message = "Senha é obrigatória")
    @Size(min = 10, max = 200, message = "Senha deve ter entre 10 e 200 caracteres")
    private String senha;

    @Pattern(regexp = "ADMIN|OPERADOR", message = "Perfil deve ser ADMIN ou OPERADOR")
    private String perfil;
}
