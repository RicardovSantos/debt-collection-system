package com.cobranca.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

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
@Table(name = "dividas")
public class Dividas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_divida")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_empresa", nullable = false)
    private Empresas empresa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_status_divida", nullable = false)
    private StatusDivida statusDivida;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_devedor", nullable = false)
    private Devedores devedor;

    @Column(nullable = false)
    private String descricao;

    @Column(name = "valor_original", precision = 12, scale = 2)
    private BigDecimal valorOriginal;

    @Column(precision = 12, scale = 2)
    private BigDecimal juros;

    @Column(precision = 12, scale = 2)
    private BigDecimal multa;
    
    @Column(name = "valor_atualizado", precision = 12, scale = 2)
    private BigDecimal valorAtualizado;

    @Column(name = "data_vencimento")
    private LocalDate vencimento;

    @CreationTimestamp
    @Column(name = "data_registro", updatable = false)
    private LocalDateTime dataRegistro;
    
    @JsonIgnore
    @OneToMany(mappedBy = "divida")
    private List<Negociacoes> negociacoes;

    @JsonIgnore
    @OneToMany(mappedBy = "divida")
    private List<Acordos> acordos;


}
