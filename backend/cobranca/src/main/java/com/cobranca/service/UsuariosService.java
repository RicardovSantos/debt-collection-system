package com.cobranca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cobranca.exception.ResourceNotFoundException;
import com.cobranca.model.Usuarios;
import com.cobranca.repository.UsuariosRepository;

@Service
public class UsuariosService {

    private final UsuariosRepository usuariosRepository;

    public UsuariosService(UsuariosRepository usuariosRepository) {
        this.usuariosRepository = usuariosRepository;
    }

    public List<Usuarios> listarUsuarios() {
        return usuariosRepository.findAll();
    }

    public Usuarios buscarUsuarioPorId(Long id) {
        return usuariosRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com id: " + id));
    }

    public void deletarUsuario(Long id) {
        usuariosRepository.deleteById(id);
    }

}
