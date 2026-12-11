package com.cobranca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cobranca.exception.ResourceNotFoundException;
import com.cobranca.model.Permissoes;
import com.cobranca.repository.PermissoesRepository;

@Service
public class PermissoesService {

    private final PermissoesRepository permissoesRepository;

    public PermissoesService(PermissoesRepository permissoesRepository) {
        this.permissoesRepository = permissoesRepository;
    }

    public List<Permissoes> listarPermissoes() {
        return permissoesRepository.findAll();
    }

    public Permissoes buscarPermissaoPorId(Long id) {
        return permissoesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Permissão não encontrada com id: " + id));
    }

    public Permissoes salvarPermissao(Permissoes permissao) {
        return permissoesRepository.save(permissao);
    }

    public void excluirPermissao(Long id) {
        permissoesRepository.deleteById(id);
    }

}
