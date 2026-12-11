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

import com.cobranca.model.HistoricoNegociacao;
import com.cobranca.service.HistoricoNegociacaoService;

@RestController
@RequestMapping("/api/historico-negociacao")
public class HistoricoNegociacaoController {

    private final HistoricoNegociacaoService historicoNegociacaoService;

    public HistoricoNegociacaoController(HistoricoNegociacaoService historicoNegociacaoService) {
        this.historicoNegociacaoService = historicoNegociacaoService;
    }

    @GetMapping
    public List<HistoricoNegociacao> listar() {
        return historicoNegociacaoService.listarHistoricoNegociacao();
    }

    @GetMapping("/{id}")
    public ResponseEntity<HistoricoNegociacao> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(historicoNegociacaoService.buscarHistoricoNegociacaoPorId(id));
    }

    @PostMapping
    public ResponseEntity<HistoricoNegociacao> criar(@RequestBody HistoricoNegociacao historicoNegociacao) {
        return ResponseEntity.status(HttpStatus.CREATED).body(historicoNegociacaoService.salvarHistoricoNegociacao(historicoNegociacao));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        historicoNegociacaoService.excluirHistoricoNegociacao(id);
        return ResponseEntity.noContent().build();
    }
}
