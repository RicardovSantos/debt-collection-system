package com.cobranca.model;

import java.util.List;

// IMPORT CORRETO ADICIONADO ABAIXO:
import jakarta.persistence.Id; 
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

@Data
@Entity
@Table(name = "status_divida")
public class StatusDivida {

    // Atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_status")
    private Long idStatus;

    @Column(name = "nome_status", nullable = false)
    private String nomeStatus;

    @JsonIgnore
    @OneToMany(mappedBy = "statusDivida")
    private List<Dividas> dividas;
}