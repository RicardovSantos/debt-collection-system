package com.cobranca.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LoginRequestDTO {

    @NotBlank(message = "Login é obrigatório")
    @Size(max = 50, message = "Login muito longo")
    private String login;

    @NotBlank(message = "Senha é obrigatória")
    @Size(max = 200, message = "Senha muito longa")
    private String senha;
}
