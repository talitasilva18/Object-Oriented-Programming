package com.fecaf.estoque_veiculos.repository;

import com.fecaf.estoque_veiculos.model.Modelo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModeloRepository extends JpaRepository<Modelo, Long> {
}