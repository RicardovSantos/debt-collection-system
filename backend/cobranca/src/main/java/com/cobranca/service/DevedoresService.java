package com.cobranca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cobranca.exception.ResourceNotFoundException;
import com.cobranca.model.Devedores;
import com.cobranca.repository.DevedoresRepository;

@Service
public class DevedoresService {


    private final DevedoresRepository devedoresRepository; 

    public DevedoresService(DevedoresRepository devedoresRepository) {
        this.devedoresRepository = devedoresRepository;
    }

    public List<Devedores> listarDevedores() {
        return devedoresRepository.findAll();
    }

    public Devedores buscarDevedorPorId(Long id) {
        return devedoresRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Devedor não encontrado com id: " + id));
    }

    public Devedores salvarDevedor(Devedores devedor) {
        return devedoresRepository.save(devedor);
    }

    public void excluirDevedor(Long id) {
        devedoresRepository.deleteById(id);
    }


}
