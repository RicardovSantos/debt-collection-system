package com.cobranca.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "status_negociacao")
public class StatusNegociacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_status_negociacao")
    private Long idStatusNegociacao;

    @Column(name = "nome_status", nullable = false)
    private String nomeStatus;

    @JsonIgnore
    @OneToMany(mappedBy = "statusNegociacao")
    private List<Negociacoes> negociacoes;

}


