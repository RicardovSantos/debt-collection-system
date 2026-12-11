package com.cobranca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Data;

@Data
public class AcordosDTO {

    private Long idAcordo;
    private Long idDivida;
    private Long idStatusAcordo;
    private BigDecimal valorTotalAcordo;
    private BigDecimal desconto;
    private LocalDate dataAcordo;
    private Integer quantidadeParcelas;

}
