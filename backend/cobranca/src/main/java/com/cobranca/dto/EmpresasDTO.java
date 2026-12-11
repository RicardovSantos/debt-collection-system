package com.cobranca.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EmpresasDTO {

    private Long id;

    @NotBlank(message = "Razão social é obrigatória")
    private String razaoSocial;

    private String nomeFantasia;

    @NotBlank(message = "CNPJ é obrigatório")
    @Size(max = 18, message = "CNPJ inválido")
    private String cnpj;

    @Email(message = "Email inválido")
    private String email;

    private String telefone;
    private String endereco;
    private String cidade;
    private String estado;

    @Size(max = 9, message = "CEP inválido")
    private String cep;

    private LocalDateTime dataCadastro;
    private Boolean status;
}
