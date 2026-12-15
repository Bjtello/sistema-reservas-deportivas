package com.puce.sistema_reservas_deportivas.services;

import com.puce.sistema_reservas_deportivas.models.Cancha;
import com.puce.sistema_reservas_deportivas.models.Cliente;
import com.puce.sistema_reservas_deportivas.repository.CanchaRepository;
import com.puce.sistema_reservas_deportivas.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CanchaService {

    private CanchaRepository canchaRepository;

    public CanchaService(CanchaRepository canchaRepository) {
        this.canchaRepository = canchaRepository;
    }

    // TRAER TODOS
    public List<Cancha> traerTodos() {
        return canchaRepository.findAll();
    }

    // TRAER UNO
    public Optional<Cancha> traerUno(int id) {
        return canchaRepository.findById(id);
    }

    // GUARDAR
    public Cancha guardar(Cancha cancha) {
        return canchaRepository.save(cancha);
    }

    // ELIMINAR
    public boolean eliminar(int id) {
        if (canchaRepository.existsById(id)) {
            canchaRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}
