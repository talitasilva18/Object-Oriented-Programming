package com.fecaf.estoque_veiculos.repository;

import com.fecaf.estoque_veiculos.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    List<Veiculo> findByStatus(String status);

    List<Veiculo> findByAno(Integer ano);
}