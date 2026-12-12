package com.puce.sistema_reservas_deportivas.controllers;

import com.puce.sistema_reservas_deportivas.models.EventoPartido;
import com.puce.sistema_reservas_deportivas.services.EventoPartidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eventos-partido")
@CrossOrigin(origins = "*")
public class EventoPartidoController {

    private final EventoPartidoService eventoService;

    public EventoPartidoController(EventoPartidoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping
    public List<EventoPartido> verTodos() {
        return eventoService.traerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventoPartido> verUno(@PathVariable int id) {
        return eventoService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<EventoPartido> guardar(@RequestBody EventoPartido evento) {
        EventoPartido nuevo = eventoService.guardar(evento);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventoPartido> actualizar(@PathVariable int id, @RequestBody EventoPartido evento) {
        return eventoService.actualizar(id, evento)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        if (eventoService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}