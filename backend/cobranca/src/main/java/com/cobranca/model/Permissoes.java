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
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
@Table(name = "permissoes")     
public class Permissoes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_permissao")
    private Long idPermissao;

    @NotBlank
    @Column(name = "nome_permissao", nullable = false, length = 50)
    private String nomePermissao;

    @NotBlank
    @Column(nullable = false, length = 200)
    private String descricao;

    @JsonIgnore
    @OneToMany(mappedBy = "permissao")
    private List<UsuarioPermissoes> usuarioPermissoes;


}
