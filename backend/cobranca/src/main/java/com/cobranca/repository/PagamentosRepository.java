package com.cobranca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cobranca.model.Pagamentos;

public interface PagamentosRepository extends JpaRepository<Pagamentos, Long> {

}
