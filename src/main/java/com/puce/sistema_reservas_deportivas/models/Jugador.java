package com.puce.sistema_reservas_deportivas.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombres;
    private String cedula;
    private boolean esArquero = false;
    private int fechasSuspension = 0;
    private boolean activo = true;
}