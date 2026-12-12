package com.puce.sistema_reservas_deportivas.services;

import com.puce.sistema_reservas_deportivas.models.Partido;
import com.puce.sistema_reservas_deportivas.repository.PartidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PartidoService {

    private final PartidoRepository partidoRepository;

    public PartidoService(PartidoRepository partidoRepository) {
        this.partidoRepository = partidoRepository;
    }

    public List<Partido> traerTodos() {
        return partidoRepository.findAll();
    }

    public Optional<Partido> traerUno(int id) {
        return partidoRepository.findById(id);
    }

    public Partido guardar(Partido partido) {
        return partidoRepository.save(partido);
    }

    public Optional<Partido> actualizar(int id, Partido datos) {
        return partidoRepository.findById(id).map(existente -> {
            existente.setFase(datos.getFase());
            existente.setJornada(datos.getJornada());
            existente.setGolesLocal(datos.getGolesLocal());
            existente.setGolesVisitante(datos.getGolesVisitante());
            existente.setPenalesLocal(datos.getPenalesLocal());
            existente.setPenalesVisitante(datos.getPenalesVisitante());
            existente.setEstado(datos.getEstado());
            existente.setPagoMesaLocal(datos.isPagoMesaLocal());
            existente.setPagoMesaVisitante(datos.isPagoMesaVisitante());
            return partidoRepository.save(existente);
        });
    }

    public boolean eliminar(int id) {
        if (partidoRepository.existsById(id)) {
            partidoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}