package com.puce.sistema_reservas_deportivas.repository;

import com.puce.sistema_reservas_deportivas.models.Cancha;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CanchaRepository extends JpaRepository<Cancha, Integer> {
}
