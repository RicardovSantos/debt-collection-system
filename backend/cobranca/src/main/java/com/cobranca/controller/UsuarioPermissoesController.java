package com.cobranca.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cobranca.model.UsuarioPermissoes;
import com.cobranca.service.UsuarioPermissoesService;

@RestController
@RequestMapping("/api/usuario-permissoes")
public class UsuarioPermissoesController {

    private final UsuarioPermissoesService usuarioPermissoesService;

    public UsuarioPermissoesController(UsuarioPermissoesService usuarioPermissoesService) {
        this.usuarioPermissoesService = usuarioPermissoesService;
    }

    @GetMapping
    public List<UsuarioPermissoes> listar() {
        return usuarioPermissoesService.listarUsuarioPermissoes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioPermissoes> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioPermissoesService.buscarUsuarioPermissaoPorId(id));
    }

    @PostMapping
    public ResponseEntity<UsuarioPermissoes> criar(@RequestBody UsuarioPermissoes usuarioPermissao) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioPermissoesService.salvarUsuarioPermissao(usuarioPermissao));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        usuarioPermissoesService.excluirUsuarioPermissao(id);
        return ResponseEntity.noContent().build();
    }
}
