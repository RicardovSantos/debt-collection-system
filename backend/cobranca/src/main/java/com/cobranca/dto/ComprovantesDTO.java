package com.cobranca.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ComprovantesDTO {

    private Long id;
    private Long idPagamento;
    private String nomeArquivo;
    private String caminhoUrlArquivo;
    private String tipoArquivo;
    private LocalDateTime dataComprovante;


}
