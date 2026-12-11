package com.cobranca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cobranca.exception.ResourceNotFoundException;
import com.cobranca.model.HistoricoNegociacao;
import com.cobranca.repository.HistoricoNegociacaoRepository;

@Service
public class HistoricoNegociacaoService {


    private final HistoricoNegociacaoRepository historicoNegociacaoRepository;

    public HistoricoNegociacaoService(HistoricoNegociacaoRepository historicoNegociacaoRepository) {
        this.historicoNegociacaoRepository = historicoNegociacaoRepository;
    }

    public List <HistoricoNegociacao> listarHistoricoNegociacao() {
        return historicoNegociacaoRepository.findAll();
    }

    public HistoricoNegociacao buscarHistoricoNegociacaoPorId(Long id) {
        return historicoNegociacaoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Histórico de negociação não encontrado com id: " + id));
    }

    public HistoricoNegociacao salvarHistoricoNegociacao(HistoricoNegociacao historicoNegociacao) {
        return historicoNegociacaoRepository.save(historicoNegociacao);
    }

    public void excluirHistoricoNegociacao(Long id) {
        historicoNegociacaoRepository.deleteById(id);
    }

}