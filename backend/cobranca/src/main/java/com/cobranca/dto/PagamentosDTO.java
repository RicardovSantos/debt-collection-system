package com.cobranca.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class PagamentosDTO {


    private Long idPagamento;
    private Long idParcela;
    private Double valorPago;
    private String formaPagamento;
    private LocalDateTime dataPagamento;
}
