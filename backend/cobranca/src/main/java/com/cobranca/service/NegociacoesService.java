package com.cobranca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cobranca.exception.ResourceNotFoundException;
import com.cobranca.model.Negociacoes;
import com.cobranca.repository.NegociacoesRepository;


@Service
public class NegociacoesService {

    private final NegociacoesRepository negociacoesRepository;

    public NegociacoesService(NegociacoesRepository negociacoesRepository) {
        this.negociacoesRepository = negociacoesRepository;
    }

    public List<Negociacoes> listarNegociacao() {
        return negociacoesRepository.findAll();
    }

    public Negociacoes buscarNegociacaoPorId(Long id) {
        return negociacoesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Negociação não encontrada com id: " + id));
    }

    public Negociacoes salvarNegociacao(Negociacoes negociacao) {
        return negociacoesRepository.save(negociacao);
    }

    public void excluirNegociacao(Long id) {
        negociacoesRepository.deleteById(id);
    }



}
