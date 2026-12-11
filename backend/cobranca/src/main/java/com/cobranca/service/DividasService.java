package com.cobranca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cobranca.exception.ResourceNotFoundException;
import com.cobranca.model.Dividas;
import com.cobranca.repository.DividasRepository;

@Service
public class DividasService {

    private final DividasRepository dividasRepository;

    public DividasService(DividasRepository dividasRepository) {
        this.dividasRepository = dividasRepository;
    }

    public List<Dividas> listarDividas() {
        return dividasRepository.findAll();
    }

    public Dividas buscarDividaPorId(Long id) {
        return dividasRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dívida não encontrada com id: " + id));
    }

    public Dividas salvarDividas(Dividas divida) {
        return dividasRepository.save(divida);
    }

    public void excluirDivida(Long id) {
        dividasRepository.deleteById(id);
    }



}
