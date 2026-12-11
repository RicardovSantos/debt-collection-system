package com.cobranca.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class DevedoresDTO {

    private Long idDevedor;
    private Long idUsuario;

    @NotBlank(message = "Nome é obrigatório")
    @Size(max = 150, message = "Nome deve ter no máximo 150 caracteres")
    private String nome;

    @NotBlank(message = "Tipo de pessoa é obrigatório (PF ou PJ)")
    private String tipoPessoa;

    @Size(max = 14, message = "CPF inválido")
    private String cpf;

    @Size(max = 18, message = "CNPJ inválido")
    private String cnpj;

    private LocalDate dataNascimento;

    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Email inválido")
    private String email;

    @NotBlank(message = "Telefone é obrigatório")
    private String telefone;

    private String endereco;
    private String cidade;
    private String estado;

    @Size(max = 9, message = "CEP inválido")
    private String cep;

    private LocalDateTime dataCadastro;
}
