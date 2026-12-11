package com.cobranca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cobranca.exception.ResourceNotFoundException;
import com.cobranca.model.Funcionarios;
import com.cobranca.repository.FuncionariosRepository;

@Service
public class FuncionariosService {

    private final FuncionariosRepository funcionariosRepository;

    public FuncionariosService(FuncionariosRepository funcionariosRepository) {
        this.funcionariosRepository = funcionariosRepository;
    }

    public List<Funcionarios> listarFuncionarios() {
        return funcionariosRepository.findAll();
    }

    public Funcionarios buscarFuncionarioPorId(Long id) {
        return funcionariosRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Funcionário não encontrado com id: " + id));
    }

    public Funcionarios salvarFuncionario(Funcionarios funcionario) {
        return funcionariosRepository.save(funcionario);
    }

    public void excluirFuncionario(Long id) {
        funcionariosRepository.deleteById(id);
    }

}
