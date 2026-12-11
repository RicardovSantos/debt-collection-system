package com.cobranca.dto;

import java.sql.Date;

import lombok.Data;

@Data
public class FuncionariosDTO {

    private Long idFuncionario;
    private Long idUsuario;
    private String nome;
    private String telefone;
    private String email;
    private String tipoPessoa;
    private String cpf;
    private String cnpj;
    private String cidade;
    private String estado;
    private String cep;
    private String cargo;
    private Date dataAdmissao;
    private String endereco;

}
