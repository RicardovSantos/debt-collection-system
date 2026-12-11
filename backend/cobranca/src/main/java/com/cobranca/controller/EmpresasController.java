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

import com.cobranca.model.Empresas;
import com.cobranca.service.EmpresasService;

@RestController
@RequestMapping("/api/empresas")
public class EmpresasController {

    private final EmpresasService empresasService;

    public EmpresasController(EmpresasService empresasService) {
        this.empresasService = empresasService;
    }

    @GetMapping
    public List<Empresas> listar() {
        return empresasService.listarEmpresas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Empresas> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(empresasService.buscarEmpresaPorId(id));
    }

    @PostMapping
    public ResponseEntity<Empresas> criar(@RequestBody Empresas empresa) {
        return ResponseEntity.status(HttpStatus.CREATED).body(empresasService.salvarEmpresas(empresa));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        empresasService.excluirEmpresa(id);
        return ResponseEntity.noContent().build();
    }
}
