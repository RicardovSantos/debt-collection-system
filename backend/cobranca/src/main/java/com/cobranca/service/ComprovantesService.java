package com.cobranca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cobranca.exception.ResourceNotFoundException;
import com.cobranca.model.Comprovantes;
import com.cobranca.repository.ComprovantesRepository;

@Service
public class ComprovantesService {

    private final ComprovantesRepository comprovantesRepository;

    public ComprovantesService(ComprovantesRepository comprovantesRepository) {
        this.comprovantesRepository = comprovantesRepository;
    }

    public List<Comprovantes> listarComprovantes() {
        return comprovantesRepository.findAll();
    }
    public Comprovantes buscarComprovantePorId(Long id) {
        return comprovantesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comprovante não encontrado com id: " + id));
    }
    public Comprovantes salvarComprovante(Comprovantes comprovante) {
        return comprovantesRepository.save(comprovante);
    }
    public void excluirComprovante(Long id) {
        comprovantesRepository.deleteById(id);
    }

}
