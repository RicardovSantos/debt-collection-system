package com.cobranca.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cobranca.model.Usuarios;

public interface UsuariosRepository extends JpaRepository<Usuarios, Long> {

    Optional<Usuarios> findByLogin(String login);

    boolean existsByLogin(String login);
}
