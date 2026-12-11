package com.cobranca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cobranca.exception.ResourceNotFoundException;
import com.cobranca.model.Parcelas;
import com.cobranca.repository.ParcelasRepository;

@Service
public class ParcelasService {

    private final ParcelasRepository parcelasRepository;

    public ParcelasService(ParcelasRepository parcelasRepository) {
        this.parcelasRepository = parcelasRepository;
    }

    public List<Parcelas> listarParcelas() {
        return parcelasRepository.findAll();
    }

    public Parcelas buscarParcelaPorId(Long id) {
        return parcelasRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Parcela não encontrada com id: " + id));
    }

    public Parcelas salvarParcela(Parcelas parcela) {
        return parcelasRepository.save(parcela);
    }

    public void excluirParcela(Long id) {
        parcelasRepository.deleteById(id);
    }

}
