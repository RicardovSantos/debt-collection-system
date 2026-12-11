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

import com.cobranca.model.Comprovantes;
import com.cobranca.service.ComprovantesService;

@RestController
@RequestMapping("/api/comprovantes")
public class ComprovantesController {

    private final ComprovantesService comprovantesService;

    public ComprovantesController(ComprovantesService comprovantesService) {
        this.comprovantesService = comprovantesService;
    }

    @GetMapping
    public List<Comprovantes> listar() {
        return comprovantesService.listarComprovantes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Comprovantes> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(comprovantesService.buscarComprovantePorId(id));
    }

    @PostMapping
    public ResponseEntity<Comprovantes> criar(@RequestBody Comprovantes comprovante) {
        return ResponseEntity.status(HttpStatus.CREATED).body(comprovantesService.salvarComprovante(comprovante));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        comprovantesService.excluirComprovante(id);
        return ResponseEntity.noContent().build();
    }
}
