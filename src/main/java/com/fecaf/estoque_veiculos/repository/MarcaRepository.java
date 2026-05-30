package com.fecaf.estoque_veiculos.repository;

import com.fecaf.estoque_veiculos.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarcaRepository extends JpaRepository<Marca, Long> {
}