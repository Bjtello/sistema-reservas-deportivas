package com.puce.sistema_reservas_deportivas.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class EventoPartido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String tipoEvento; // GOL, AMARILLA, ROJA_DIRECTA, GOL_RECIBIDO_ARQUERO
    private int minuto;
    private double multaGenerada = 0.0;
    private boolean multaPagada = false;

    @ManyToOne
    @JoinColumn(name = "partido_id", nullable = false)
    private Partido partido;

    @ManyToOne
    @JoinColumn(name = "jugador_id", nullable = false)
    private Jugador jugador;
}