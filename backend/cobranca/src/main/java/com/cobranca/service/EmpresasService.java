package com.cobranca.service;

import java.util.List;


import org.springframework.stereotype.Service;

import com.cobranca.exception.ResourceNotFoundException;
import com.cobranca.model.Empresas;
import com.cobranca.repository.EmpresasRepository;

@Service
public class EmpresasService {

    private final EmpresasRepository empresasRepository;

    public EmpresasService(EmpresasRepository empresasRepository) {
        this.empresasRepository = empresasRepository;
    }

    public List<Empresas> listarEmpresas() {
        return empresasRepository.findAll();
    }
    public Empresas buscarEmpresaPorId(Long id) {
        return empresasRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empresa não encontrada com id: " + id));
    }
    public Empresas salvarEmpresas(Empresas empresa) {
        return empresasRepository.save(empresa);

    }
    public void excluirEmpresa(Long id) {
        empresasRepository.deleteById(id);
    }


}
