package com.puce.sistema_reservas_deportivas.repository;

import com.puce.sistema_reservas_deportivas.models.EventoPartido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoPartidoRepository extends JpaRepository<EventoPartido, Integer> {
}