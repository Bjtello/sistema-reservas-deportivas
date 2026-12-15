package com.puce.sistema_reservas_deportivas.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Campeonato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre;
    private String modalidad; // FUTBOL_6, FUTBOL_7, FUTBOL_8
    private int cupoMaximo; // 12 o 16
    private LocalDate fechaInicio;
    private double costoInscripcion;
    private double montoGarantia;
    private double costoPartidoArbitraje;
    private double multaAmarilla = 2.0;
    private double multaRoja = 5.0;
    private int jornadaActual = 0;
    private String estado = "INSCRIPCIONES_ABIERTAS";

}
