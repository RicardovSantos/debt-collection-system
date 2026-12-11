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

import com.cobranca.model.Funcionarios;
import com.cobranca.service.FuncionariosService;

@RestController
@RequestMapping("/api/funcionarios")
public class FuncionariosController {

    private final FuncionariosService funcionariosService;

    public FuncionariosController(FuncionariosService funcionariosService) {
        this.funcionariosService = funcionariosService;
    }

    @GetMapping
    public List<Funcionarios> listar() {
        return funcionariosService.listarFuncionarios();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Funcionarios> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(funcionariosService.buscarFuncionarioPorId(id));
    }

    @PostMapping
    public ResponseEntity<Funcionarios> criar(@RequestBody Funcionarios funcionario) {
        return ResponseEntity.status(HttpStatus.CREATED).body(funcionariosService.salvarFuncionario(funcionario));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        funcionariosService.excluirFuncionario(id);
        return ResponseEntity.noContent().build();
    }
}
