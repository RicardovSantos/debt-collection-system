package com.cobranca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DividasDTO {

    private Long id;

    @NotNull(message = "Empresa é obrigatória")
    private Long idEmpresa;

    @NotNull(message = "Devedor é obrigatório")
    private Long idDevedor;

    @NotNull(message = "Status da dívida é obrigatório")
    private Long idStatusDivida;

    @NotBlank(message = "Descrição é obrigatória")
    private String descricao;

    @NotNull(message = "Valor original é obrigatório")
    @DecimalMin(value = "0.01", message = "Valor original deve ser maior que zero")
    private BigDecimal valorOriginal;

    private BigDecimal juros;
    private BigDecimal multa;
    private BigDecimal valorAtualizado;

    @NotNull(message = "Vencimento é obrigatório")
    private LocalDate vencimento;

    private LocalDateTime dataRegistro;

}
