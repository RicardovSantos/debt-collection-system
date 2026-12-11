package com.cobranca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cobranca.exception.ResourceNotFoundException;
import com.cobranca.model.Acordos;
import com.cobranca.repository.AcordosRepository;

@Service
public class AcordosService {

    private final AcordosRepository acordosRepository;

    public AcordosService(AcordosRepository acordosRepository) {
        this.acordosRepository = acordosRepository;
    }

    public List<Acordos> listarAcordos() {
        return acordosRepository.findAll();
    }

    public Acordos buscarAcordoPorId(Long id) {
        return acordosRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Acordo não encontrado com id: " + id));
    }

    public Acordos salvarAcordo(Acordos acordo) {
        return acordosRepository.save(acordo);
    }

    public void excluirAcordo(Long id) {
        acordosRepository.deleteById(id);
    }


}
