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
@Table(name = "parcelas")
public class Parcelas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_parcela")
    private Long idParcela;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_acordo", nullable = false)
    private Acordos acordo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_status_parcela", nullable = false)
    private StatusParcela statusParcela;

    @Column(name = "numero_parcela")
    private Integer numeroParcela;

    @Column(name = "data_vencimento")
    private LocalDate dataVencimento;
    
    @Column(name = "valor_parcela", precision = 12, scale = 2)
    private BigDecimal valorParcela;

    @JsonIgnore
    @OneToMany(mappedBy = "parcela")
    private List<Pagamentos> pagamentos;

}
