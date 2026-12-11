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

import com.cobranca.model.Devedores;
import com.cobranca.service.DevedoresService;

@RestController
@RequestMapping("/api/devedores")
public class DevedoresController {

    private final DevedoresService devedoresService;

    public DevedoresController(DevedoresService devedoresService) {
        this.devedoresService = devedoresService;
    }

    @GetMapping
    public List<Devedores> listar() {
        return devedoresService.listarDevedores();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Devedores> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(devedoresService.buscarDevedorPorId(id));
    }

    @PostMapping
    public ResponseEntity<Devedores> criar(@RequestBody Devedores devedores) {
        return ResponseEntity.status(HttpStatus.CREATED).body(devedoresService.salvarDevedor(devedores));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        devedoresService.excluirDevedor(id);
        return ResponseEntity.noContent().build();
    }
}
