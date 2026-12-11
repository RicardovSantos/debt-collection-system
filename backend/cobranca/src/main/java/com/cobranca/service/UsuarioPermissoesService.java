package com.cobranca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cobranca.exception.ResourceNotFoundException;
import com.cobranca.model.UsuarioPermissoes;
import com.cobranca.repository.UsuarioPermissoesRepository;

@Service
public class UsuarioPermissoesService {

    private final UsuarioPermissoesRepository usuarioPermissoesRepository;

    public UsuarioPermissoesService(UsuarioPermissoesRepository usuarioPermissoesRepository) {
        this.usuarioPermissoesRepository = usuarioPermissoesRepository;
    }

    public List<UsuarioPermissoes> listarUsuarioPermissoes() {
        return usuarioPermissoesRepository.findAll();
    }

    public UsuarioPermissoes buscarUsuarioPermissaoPorId(Long id) {
        return usuarioPermissoesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("UsuarioPermissão não encontrada com id: " + id));
    }

    public UsuarioPermissoes salvarUsuarioPermissao(UsuarioPermissoes usuarioPermissao) {
        return usuarioPermissoesRepository.save(usuarioPermissao);
    }

    public void excluirUsuarioPermissao(Long id) {
        usuarioPermissoesRepository.deleteById(id);
    }

}
