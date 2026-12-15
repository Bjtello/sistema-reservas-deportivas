package com.puce.sistema_reservas_deportivas.repository;

import com.puce.sistema_reservas_deportivas.models.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservaRepository extends JpaRepository<Reserva, Integer> {
}
