package com.puce.sistema_reservas_deportivas.services;

import com.puce.sistema_reservas_deportivas.models.Reserva;
import com.puce.sistema_reservas_deportivas.repository.ReservaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReservaService {

    private ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    // TRAER TODOS
    public List<Reserva> traerTodos() {
        return reservaRepository.findAll();
    }

    // TRAER UNO
    public Optional<Reserva> traerUno(int id) {
        return reservaRepository.findById(id);
    }

    // GUARDAR
    public Reserva guardar(Reserva reserva) {
        return reservaRepository.save(reserva);
    }

    // ELIMINAR
    public boolean eliminar(int id) {
        if (reservaRepository.existsById(id)) {
            reservaRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

}
