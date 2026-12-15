package com.puce.sistema_reservas_deportivas.repository;

import com.puce.sistema_reservas_deportivas.models.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}
