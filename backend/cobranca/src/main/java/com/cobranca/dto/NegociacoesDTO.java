package com.cobranca.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class NegociacoesDTO {

    private Long idNegociacao;
    private Long idDivida;
    private Long idFuncionario;
    private Long idStatusNegociacao;
    private String observacoes;
    private LocalDateTime dataNegociacao;

}
