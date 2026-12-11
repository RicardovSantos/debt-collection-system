package com.cobranca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cobranca.model.Negociacoes;

public interface NegociacoesRepository extends JpaRepository <Negociacoes, Long> {

    

}
