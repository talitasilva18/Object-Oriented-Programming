package com.fecaf.estoque_veiculos.service;

import com.fecaf.estoque_veiculos.model.Veiculo;
import com.fecaf.estoque_veiculos.repository.VeiculoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeiculoService {

    private final VeiculoRepository repository;

    public VeiculoService(VeiculoRepository repository) {
        this.repository = repository;
    }

    public List<Veiculo> listar() {
        return repository.findAll();
    }

    public Veiculo salvar(Veiculo veiculo) {
        return repository.save(veiculo);
    }

    public Veiculo atualizar(Long id, Veiculo veiculo) {
        veiculo.setId(id);
        return repository.save(veiculo);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    public List<Veiculo> buscarPorStatus(String status) {
        return repository.findByStatus(status);
    }

    public List<Veiculo> buscarPorAno(Integer ano) {
        return repository.findByAno(ano);
    }
}