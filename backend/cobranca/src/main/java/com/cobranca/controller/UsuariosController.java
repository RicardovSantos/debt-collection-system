package com.cobranca.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cobranca.model.Usuarios;
import com.cobranca.service.UsuariosService;

@RestController
@RequestMapping("/api/usuarios")
public class UsuariosController {

    private final UsuariosService usuariosService;

    public UsuariosController(UsuariosService usuariosService) {
        this.usuariosService = usuariosService;
    }

    @GetMapping
    public List<Usuarios> listar() {
        return usuariosService.listarUsuarios();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuarios> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(usuariosService.buscarUsuarioPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        usuariosService.deletarUsuario(id);
        return ResponseEntity.noContent().build();
    }
}
