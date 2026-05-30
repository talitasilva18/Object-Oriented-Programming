package com.fecaf.estoque_veiculos.service;

import com.fecaf.estoque_veiculos.model.Marca;
import com.fecaf.estoque_veiculos.repository.MarcaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarcaService {

    private final MarcaRepository repository;

    public MarcaService(MarcaRepository repository) {
        this.repository = repository;
    }

    public List<Marca> listar() {
        return repository.findAll();
    }

    public Marca salvar(Marca marca) {
        return repository.save(marca);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}