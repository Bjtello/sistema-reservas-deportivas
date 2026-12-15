package com.puce.sistema_reservas_deportivas.services;

import com.puce.sistema_reservas_deportivas.models.Equipo;
import com.puce.sistema_reservas_deportivas.repository.EquipoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EquipoService {

    private EquipoRepository equipoRepository;

    public EquipoService(EquipoRepository equipoRepository) {
        this.equipoRepository = equipoRepository;
    }

    // TRAER TODOS
    public List<Equipo> traerTodos() {
        return equipoRepository.findAll();
    }

    // TRAER UNO
    public Optional<Equipo> traerUno(int id) {
        return equipoRepository.findById(id);
    }

    // GUARDAR
    public Equipo guardar(Equipo equipo) {
        return equipoRepository.save(equipo);
    }

    // ELIMINAR
    public boolean eliminar(int id) {
        if (equipoRepository.existsById(id)) {
            equipoRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

}
