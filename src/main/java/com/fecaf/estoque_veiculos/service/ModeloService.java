package com.fecaf.estoque_veiculos.service;

import com.fecaf.estoque_veiculos.model.Modelo;
import com.fecaf.estoque_veiculos.repository.ModeloRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModeloService {

    private final ModeloRepository repository;

    public ModeloService(ModeloRepository repository) {
        this.repository = repository;
    }

    public List<Modelo> listar() {
        return repository.findAll();
    }

    public Modelo salvar(Modelo modelo) {
        return repository.save(modelo);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}