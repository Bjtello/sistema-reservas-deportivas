package com.puce.sistema_reservas_deportivas.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
}