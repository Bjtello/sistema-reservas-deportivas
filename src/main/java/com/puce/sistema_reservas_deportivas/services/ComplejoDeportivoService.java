package com.puce.sistema_reservas_deportivas.services;

import com.puce.sistema_reservas_deportivas.models.ComplejoDeportivo;
import com.puce.sistema_reservas_deportivas.repository.ComplejoDeportivoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ComplejoDeportivoService {

    private ComplejoDeportivoRepository complejoDeportivoRepository;

    public ComplejoDeportivoService(ComplejoDeportivoRepository complejoDeportivoRepository) {
        this.complejoDeportivoRepository = complejoDeportivoRepository;
    }

    // TRAER TODOS
    public List<ComplejoDeportivo> traerTodos() {
        return complejoDeportivoRepository.findAll();
    }

    // TRAER UNO
    public Optional<ComplejoDeportivo> traerUno(int id) {
        return complejoDeportivoRepository.findById(id);
    }

    // GUARDAR
    public ComplejoDeportivo guardar(ComplejoDeportivo complejoDeportivo) {
        return complejoDeportivoRepository.save(complejoDeportivo);
    }

    // ELIMINAR
    public boolean eliminar(int id) {
        if (complejoDeportivoRepository.existsById(id)) {
            complejoDeportivoRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}
