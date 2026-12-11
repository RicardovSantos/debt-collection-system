package com.cobranca.model;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "usuarios")
public class Usuarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long idUsuario;

    @Column(nullable = false, unique = true)
    private String login;

    @JsonIgnore
    @Column(nullable = false)
    private String senhaHash;

    /** ADMIN gerencia usuários e exclui dados; OPERADOR (padrão) só lê e grava. */
    @Column(length = 20)
    private String perfil = "OPERADOR";

    @CreationTimestamp
    @Column(name = "ultimo_login", updatable = false)
    private LocalDateTime ultimoLogin;

    // CORREÇÃO: mappedBy mudou de "usuarios" para "usuario" (singular)
    @JsonIgnore
    @OneToMany(mappedBy = "usuario")
    private List<HistoricoNegociacao> historicoNegociacoes;

    // CORREÇÃO: mappedBy mudou de "usuarios" para "usuario" (singular)
    @JsonIgnore
    @OneToMany(mappedBy = "usuario")
    private List<Devedores> devedores;

    // CORREÇÃO: mappedBy mudou de "usuarios" para "usuario" (singular)
    @JsonIgnore
    @OneToOne(mappedBy = "usuario")
    private Funcionarios funcionario;

    // CORREÇÃO: mappedBy mudou de "usuarios" para "usuario" (singular)
    @JsonIgnore
    @OneToMany(mappedBy = "usuario")
    private List<UsuarioPermissoes> usuarioPermissoes;

}