package com.puce.sistema_reservas_deportivas.repository;

import com.puce.sistema_reservas_deportivas.models.ComplejoDeportivo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComplejoDeportivoRepository extends JpaRepository<ComplejoDeportivo, Integer> {
}
