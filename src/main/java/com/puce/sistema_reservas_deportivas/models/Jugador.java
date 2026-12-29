package com.puce.sistema_reservas_deportivas.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombres;

    @Column(unique = true)
    private String cedula;

    private boolean esArquero = false;
    private int fechasSuspension = 0;
    private boolean activo = true;

    @ManyToOne
    @JoinColumn(name = "equipo_id", nullable = false)
    private Equipo equipo;
}