package com.puce.sistema_reservas_deportivas.models;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Partido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String fase; // GRUPOS, CUARTOS, SEMIFINAL, FINAL
    private int jornada; // 1, 2, 3...
    private LocalDateTime fechaHora;
    private int golesLocal = 0;
    private int golesVisitante = 0;
    private Integer penalesLocal;
    private Integer penalesVisitante;
    private String estado = "PROGRAMADO"; // PROGRAMADO, FINALIZADO, WO_LOCAL, WO_VISITANTE
    private boolean pagoMesaLocal = false;
    private boolean pagoMesaVisitante = false;

    @ManyToOne
    @JoinColumn(name = "campeonato_id", nullable = false)
    private Campeonato campeonato;

    @ManyToOne
    @JoinColumn(name = "cancha_id", nullable = false)
    private Cancha cancha;

    @ManyToOne
    @JoinColumn(name = "equipo_local_id", nullable = false)
    private Equipo equipoLocal;

    @ManyToOne
    @JoinColumn(name = "equipo_visitante_id", nullable = false)
    private Equipo equipoVisitante;
}