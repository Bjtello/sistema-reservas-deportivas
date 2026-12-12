package com.puce.sistema_reservas_deportivas.services;

import com.puce.sistema_reservas_deportivas.models.Jugador;
import com.puce.sistema_reservas_deportivas.repository.JugadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JugadorService {

    private final JugadorRepository jugadorRepository;

    public JugadorService(JugadorRepository jugadorRepository) {
        this.jugadorRepository = jugadorRepository;
    }

    public List<Jugador> traerTodos() {
        return jugadorRepository.findAll();
    }

    public Optional<Jugador> traerUno(int id) {
        return jugadorRepository.findById(id);
    }

    public Jugador guardar(Jugador jugador) {
        return jugadorRepository.save(jugador);
    }

    public Optional<Jugador> actualizar(int id, Jugador datos) {
        return jugadorRepository.findById(id).map(existente -> {
            existente.setNombres(datos.getNombres());
            existente.setCedula(datos.getCedula());
            existente.setEsArquero(datos.isEsArquero());
            existente.setFechasSuspension(datos.getFechasSuspension());
            existente.setActivo(datos.isActivo());
            return jugadorRepository.save(existente);
        });
    }

    public boolean eliminar(int id) {
        if (jugadorRepository.existsById(id)) {
            jugadorRepository.deleteById(id);
            return true;
        }
        return false;
    }
}