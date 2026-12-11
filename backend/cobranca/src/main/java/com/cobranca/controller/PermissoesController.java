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

import com.cobranca.model.Permissoes;
import com.cobranca.service.PermissoesService;

@RestController
@RequestMapping("/api/permissoes")
public class PermissoesController {

    private final PermissoesService permissoesService;

    public PermissoesController(PermissoesService permissoesService) {
        this.permissoesService = permissoesService;
    }

    @GetMapping
    public List<Permissoes> listar() {
        return permissoesService.listarPermissoes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Permissoes> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(permissoesService.buscarPermissaoPorId(id));
    }

    @PostMapping
    public ResponseEntity<Permissoes> criar(@RequestBody Permissoes permissao) {
        return ResponseEntity.status(HttpStatus.CREATED).body(permissoesService.salvarPermissao(permissao));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        permissoesService.excluirPermissao(id);
        return ResponseEntity.noContent().build();
    }
}
