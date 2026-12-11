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

import com.cobranca.model.Pagamentos;
import com.cobranca.service.PagamentosService;

@RestController
@RequestMapping("/api/pagamentos")
public class PagamentosController {

    private final PagamentosService pagamentosService;

    public PagamentosController(PagamentosService pagamentosService) {
        this.pagamentosService = pagamentosService;
    }

    @GetMapping
    public List<Pagamentos> listar() {
        return pagamentosService.listarPagamentos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pagamentos> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pagamentosService.buscarPagamentoPorId(id));
    }

    @PostMapping
    public ResponseEntity<Pagamentos> criar(@RequestBody Pagamentos pagamento) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pagamentosService.salvarPagamento(pagamento));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        pagamentosService.excluirPagamento(id);
        return ResponseEntity.noContent().build();
    }
}
