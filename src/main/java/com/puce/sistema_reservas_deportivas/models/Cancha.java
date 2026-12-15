package com.puce.sistema_reservas_deportivas.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Cancha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre;
    private String tipoSuperficie;
    private int capacidad;
    private double tarifaDiurna;
    private double tarifaNocturna;
    private boolean disponible = true;
}

