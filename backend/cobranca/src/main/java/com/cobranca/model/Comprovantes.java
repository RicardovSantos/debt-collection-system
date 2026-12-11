package com.cobranca.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
@Table(name = "comprovantes")
public class Comprovantes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_comprovante")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pagamento", nullable = false)
    private Pagamentos pagamento;

    @NotBlank
    @Column(name = "nome_arquivo", nullable = false, length = 100)
    private String nomeArquivo;

    @Column
    private String caminhoUrlArquivo;

    @NotBlank
    @Column(name = "tipo_arquivo", nullable = false, length = 20)
    private String tipoArquivo;

    @CreationTimestamp
    @Column(name = "data_comprovante", updatable = false)
    private LocalDateTime dataComprovante;

}
