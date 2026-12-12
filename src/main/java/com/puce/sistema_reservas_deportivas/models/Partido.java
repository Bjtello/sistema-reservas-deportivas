package com.puce.sistema_reservas_deportivas.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Partido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String fase; // GRUPOS, CUARTOS, SEMIFINAL, FINAL
    private int jornada; // 1, 2, 3...
    private int golesLocal = 0;
    private int golesVisitante = 0;
    private Integer penalesLocal;
    private Integer penalesVisitante;
    private String estado = "PROGRAMADO"; // PROGRAMADO, FINALIZADO, WO_LOCAL, WO_VISITANTE
    private boolean pagoMesaLocal = false;
    private boolean pagoMesaVisitante = false;
}