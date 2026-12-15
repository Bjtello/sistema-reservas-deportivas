package com.puce.sistema_reservas_deportivas.service;

import com.puce.sistema_reservas_deportivas.models.Cliente;
import com.puce.sistema_reservas_deportivas.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> traerTodos() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> traerUno(int id) {
        return clienteRepository.findById(id);
    }

    public Cliente guardar(Cliente cliente) {
        // Validación Fase 5: cédula única
        if (cliente.getId() == 0 && clienteRepository.existsByCedula(cliente.getCedula())) {
            throw new IllegalArgumentException("Ya existe un cliente registrado con la cédula " + cliente.getCedula());
        }
        return clienteRepository.save(cliente);
    }

    public Optional<Cliente> actualizar(int id, Cliente datos) {
        return clienteRepository.findById(id).map(existente -> {
            existente.setNombres(datos.getNombres());
            existente.setCedula(datos.getCedula());
            existente.setTelefono(datos.getTelefono());
            existente.setCorreo(datos.getCorreo());
            return clienteRepository.save(existente);
        });
    }

    public boolean eliminar(int id) {
        if (clienteRepository.existsById(id)) {
            clienteRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
