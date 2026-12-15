package com.puce.sistema_reservas_deportivas.service;

import com.puce.sistema_reservas_deportivas.models.ComplejoDeportivo;
import com.puce.sistema_reservas_deportivas.repository.ComplejoDeportivoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ComplejoDeportivoService {

    private final ComplejoDeportivoRepository complejoRepository;

    public ComplejoDeportivoService(ComplejoDeportivoRepository complejoRepository) {
        this.complejoRepository = complejoRepository;
    }

    public List<ComplejoDeportivo> traerTodos() {
        return complejoRepository.findAll();
    }

    public Optional<ComplejoDeportivo> traerUno(int id) {
        return complejoRepository.findById(id);
    }

    public ComplejoDeportivo guardar(ComplejoDeportivo complejo) {
        // Validación Fase 5: hora de apertura menor a hora de cierre
        if (complejo.getHoraApertura() != null && complejo.getHoraCierre() != null
                && !complejo.getHoraApertura().isBefore(complejo.getHoraCierre())) {
            throw new IllegalArgumentException("La hora de apertura debe ser anterior a la hora de cierre");
        }
        return complejoRepository.save(complejo);
    }

    public Optional<ComplejoDeportivo> actualizar(int id, ComplejoDeportivo datos) {
        return complejoRepository.findById(id).map(existente -> {
            existente.setNombre(datos.getNombre());
            existente.setDireccion(datos.getDireccion());
            existente.setTelefono(datos.getTelefono());
            existente.setHoraApertura(datos.getHoraApertura());
            existente.setHoraCierre(datos.getHoraCierre());
            existente.setActivo(datos.isActivo());
            return guardar(existente);
        });
    }

    public boolean eliminar(int id) {
        if (complejoRepository.existsById(id)) {
            complejoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
