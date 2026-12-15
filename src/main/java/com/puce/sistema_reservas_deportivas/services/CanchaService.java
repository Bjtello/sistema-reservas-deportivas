package com.puce.sistema_reservas_deportivas.service;

import com.puce.sistema_reservas_deportivas.models.Cancha;
import com.puce.sistema_reservas_deportivas.repository.CanchaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CanchaService {
    private final CanchaRepository canchaRepository;

    public CanchaService(CanchaRepository canchaRepository) {
        this.canchaRepository = canchaRepository;
    }

    public List<Cancha> traerTodos() {
        return canchaRepository.findAll();
    }

    public Optional<Cancha> traerUno(int id) {
        return canchaRepository.findById(id);
    }

    // Consultas Fase 5 y 6
    public List<Cancha> traerPorComplejo(int complejoId) {
        return canchaRepository.findByComplejoDeportivoId(complejoId);
    }

    public List<Cancha> traerDisponibles() {
        return canchaRepository.findByDisponibleTrue();
    }

    public Cancha guardar(Cancha cancha) {
        return canchaRepository.save(cancha);
    }

    public Optional<Cancha> actualizar(int id, Cancha datos) {
        return canchaRepository.findById(id).map(existente -> {
            existente.setNombre(datos.getNombre());
            existente.setTipoSuperficie(datos.getTipoSuperficie());
            existente.setCapacidad(datos.getCapacidad());
            existente.setTarifaDiurna(datos.getTarifaDiurna());
            existente.setTarifaNocturna(datos.getTarifaNocturna());
            existente.setDisponible(datos.isDisponible());
            existente.setComplejoDeportivo(datos.getComplejoDeportivo());
            return canchaRepository.save(existente);
        });
    }

    public boolean eliminar(int id) {
        if (canchaRepository.existsById(id)) {
            canchaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
