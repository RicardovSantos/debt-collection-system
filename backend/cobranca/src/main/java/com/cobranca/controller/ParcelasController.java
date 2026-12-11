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

import com.cobranca.model.Parcelas;
import com.cobranca.service.ParcelasService;

@RestController
@RequestMapping("/api/parcelas")
public class ParcelasController {

    private final ParcelasService parcelasService;

    public ParcelasController(ParcelasService parcelasService) {
        this.parcelasService = parcelasService;
    }

    @GetMapping
    public List<Parcelas> listar() {
        return parcelasService.listarParcelas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Parcelas> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(parcelasService.buscarParcelaPorId(id));
    }

    @PostMapping
    public ResponseEntity<Parcelas> criar(@RequestBody Parcelas parcela) {
        return ResponseEntity.status(HttpStatus.CREATED).body(parcelasService.salvarParcela(parcela));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        parcelasService.excluirParcela(id);
        return ResponseEntity.noContent().build();
    }
}
