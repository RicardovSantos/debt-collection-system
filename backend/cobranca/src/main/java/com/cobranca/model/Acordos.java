package com.cobranca.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "acordos")
public class Acordos {

    // Atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_acordo")
    private Long idAcordo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_divida", nullable = false)
    private Dividas divida;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_status_acordo", nullable = false)
    private StatusAcordo statusAcordo;

    @Column(name = "valor_total_acordo", precision = 12, scale = 2)
    private BigDecimal valorTotalAcordo;

    @Column(precision = 12, scale = 2)
    private BigDecimal desconto;

    @Column(name = "data_acordo")
    private LocalDate dataAcordo;

    @Column(name = "quantidade_parcelas")
    private Integer quantidadeParcelas;

    @JsonIgnore
    @OneToMany(mappedBy = "acordo")
    private List<Parcelas> parcelas;

}
