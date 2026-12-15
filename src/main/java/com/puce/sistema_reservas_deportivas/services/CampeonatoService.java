package com.puce.sistema_reservas_deportivas.services;

import com.puce.sistema_reservas_deportivas.models.Campeonato;
import com.puce.sistema_reservas_deportivas.repository.CampeonatoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CampeonatoService {

    private CampeonatoRepository campeonatoRepository;

    public CampeonatoService(CampeonatoRepository campeonatoRepository) {
        this.campeonatoRepository = campeonatoRepository;
    }

    // TRAER TODOS
    public List<Campeonato> traerTodos() {
        return campeonatoRepository.findAll();
    }

    // TRAER UNO
    public Optional<Campeonato> traerUno(int id) {
        return campeonatoRepository.findById(id);
    }

    // GUARDAR
    public Campeonato guardar(Campeonato campeonato) {
        return campeonatoRepository.save(campeonato);
    }

    // ELIMINAR
    public boolean eliminar(int id) {
        if (campeonatoRepository.existsById(id)) {
            campeonatoRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

}
