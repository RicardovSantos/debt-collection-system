package com.cobranca.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class HistoricoNegociacaoDTO {

    public Long idHistorico;
    public Long idUsuario;
    public Long idNegociacao;
    public LocalDateTime dataEvento;
    public String descricao;

}
