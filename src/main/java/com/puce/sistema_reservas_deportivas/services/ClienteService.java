package com.puce.sistema_reservas_deportivas.services;

import com.puce.sistema_reservas_deportivas.models.Cliente;
import com.puce.sistema_reservas_deportivas.models.ComplejoDeportivo;
import com.puce.sistema_reservas_deportivas.repository.ClienteRepository;
import com.puce.sistema_reservas_deportivas.repository.ComplejoDeportivoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    // TRAER TODOS
    public List<Cliente> traerTodos() {
        return clienteRepository.findAll();
    }

    // TRAER UNO
    public Optional<Cliente> traerUno(int id) {
        return clienteRepository.findById(id);
    }

    // GUARDAR
    public Cliente guardar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    // ELIMINAR
    public boolean eliminar(int id) {
        if (clienteRepository.existsById(id)) {
            clienteRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}
