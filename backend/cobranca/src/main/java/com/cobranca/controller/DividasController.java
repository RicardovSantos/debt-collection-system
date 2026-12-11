package com.cobranca.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cobranca.model.Dividas;
import com.cobranca.service.DividasService;

@RestController
@RequestMapping("/api/dividas")
public class DividasController {

    private final DividasService dividasService;

    public DividasController(DividasService dividasService) {
        this.dividasService = dividasService;
    }

    @GetMapping
    public List<Dividas> listar() {
        return dividasService.listarDividas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dividas> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(dividasService.buscarDividaPorId(id));
    }

    @PostMapping
    public ResponseEntity<Dividas> criar(@RequestBody Dividas dividas) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dividasService.salvarDividas(dividas));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        dividasService.excluirDivida(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Dividas> atualizar(@PathVariable Long id, @RequestBody Dividas dividaAtualizada) {
        Dividas existente = dividasService.buscarDividaPorId(id);
        existente.setDescricao(dividaAtualizada.getDescricao());
        existente.setValorOriginal(dividaAtualizada.getValorOriginal());
        existente.setVencimento(dividaAtualizada.getVencimento());
        return ResponseEntity.ok(dividasService.salvarDividas(existente));
    }
}