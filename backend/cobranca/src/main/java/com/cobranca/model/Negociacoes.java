package com.cobranca.model;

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
@Table(name = "negociacoes")
public class Negociacoes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_negociacao")
    private Long idNegociacao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_divida", nullable = false)
    private Dividas divida;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_funcionario", nullable = false)
    private Funcionarios funcionario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_status_negociacao", nullable = false)
    private StatusNegociacao statusNegociacao;

    @Column(length = 250)
    private String observacoes;
    
    @CreationTimestamp
    @Column(name = "data_negociacao", updatable = false)
    private LocalDateTime dataNegociacao;

    @JsonIgnore
    @OneToMany(mappedBy = "negociacao")
    private List<HistoricoNegociacao> historicoNegociacoes;

}

