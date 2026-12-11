package com.cobranca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cobranca.exception.ResourceNotFoundException;
import com.cobranca.model.Pagamentos;
import com.cobranca.repository.PagamentosRepository;

@Service
public class PagamentosService {


    private final PagamentosRepository pagamentosRepository;

    public PagamentosService(PagamentosRepository pagamentosRepository) {
        this.pagamentosRepository = pagamentosRepository;
    }

    public List<Pagamentos> listarPagamentos() {
        return pagamentosRepository.findAll();
    }

    public Pagamentos buscarPagamentoPorId(Long id) {
        return pagamentosRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pagamento não encontrado com id: " + id));
    }

    public Pagamentos salvarPagamento(Pagamentos pagamento) {
        return pagamentosRepository.save(pagamento);
    }

    public void excluirPagamento(Long id) {
        pagamentosRepository.deleteById(id);
    }

}
