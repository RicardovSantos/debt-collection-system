package com.cobranca.model;

import java.util.List;
import jakarta.persistence.Id;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "status_parcela")
public class StatusParcela {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_status_parcela")
    private Long idStatusParcela;

    @Column(name = "nome_status", nullable = false)
    private String nomeStatus;

    @JsonIgnore
    @OneToMany(mappedBy = "statusParcela")
    private List<Parcelas> parcelas;

}
