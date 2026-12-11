package com.cobranca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Data;

@Data
public class ParcelasDTO {


    private Long idParcela;
    private Long idAcordo;
    private Long idStatusParcela;
    private Integer numeroParcela;
    private LocalDate dataVencimento;
    private BigDecimal valorParcela;


}
