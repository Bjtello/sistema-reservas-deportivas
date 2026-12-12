package com.puce.sistema_reservas_deportivas.services;

import com.puce.sistema_reservas_deportivas.models.EventoPartido;
import com.puce.sistema_reservas_deportivas.repository.EventoPartidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EventoPartidoService {

    private final EventoPartidoRepository eventoRepository;

    public EventoPartidoService(EventoPartidoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }

    public List<EventoPartido> traerTodos() {
        return eventoRepository.findAll();
    }

    public Optional<EventoPartido> traerUno(int id) {
        return eventoRepository.findById(id);
    }

    public EventoPartido guardar(EventoPartido evento) {
        return eventoRepository.save(evento);
    }

    public Optional<EventoPartido> actualizar(int id, EventoPartido datos) {
        return eventoRepository.findById(id).map(existente -> {
            existente.setTipoEvento(datos.getTipoEvento());
            existente.setMinuto(datos.getMinuto());
            existente.setMultaGenerada(datos.getMultaGenerada());
            existente.setMultaPagada(datos.isMultaPagada());
            return eventoRepository.save(existente);
        });
    }

    public boolean eliminar(int id) {
        if (eventoRepository.existsById(id)) {
            eventoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}