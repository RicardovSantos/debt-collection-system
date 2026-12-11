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

import com.cobranca.model.Negociacoes;
import com.cobranca.service.NegociacoesService;

@RestController
@RequestMapping("/api/negociacoes")
public class NegociacoesController {

    private final NegociacoesService negociacoesService;

    public NegociacoesController(NegociacoesService negociacoesService) {
        this.negociacoesService = negociacoesService;
    }

    @GetMapping
    public List<Negociacoes> listar() {
        return negociacoesService.listarNegociacao();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Negociacoes> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(negociacoesService.buscarNegociacaoPorId(id));
    }

    @PostMapping
    public ResponseEntity<Negociacoes> criar(@RequestBody Negociacoes negociacao) {
        return ResponseEntity.status(HttpStatus.CREATED).body(negociacoesService.salvarNegociacao(negociacao));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        negociacoesService.excluirNegociacao(id);
        return ResponseEntity.noContent().build();
    }
}
