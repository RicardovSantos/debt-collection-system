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

import com.cobranca.model.Acordos;
import com.cobranca.service.AcordosService;

@RestController
@RequestMapping("/api/acordos")
public class AcordosController {

    private final AcordosService acordosService;

    public AcordosController(AcordosService acordosService) {
        this.acordosService = acordosService;
    }

    @GetMapping
    public List<Acordos> listar() {
        return acordosService.listarAcordos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Acordos> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(acordosService.buscarAcordoPorId(id));
    }

    @PostMapping
    public ResponseEntity<Acordos> criar(@RequestBody Acordos acordo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(acordosService.salvarAcordo(acordo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        acordosService.excluirAcordo(id);
        return ResponseEntity.noContent().build();
    }
}
