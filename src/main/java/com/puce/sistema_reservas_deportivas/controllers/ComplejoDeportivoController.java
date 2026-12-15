package com.puce.sistema_reservas_deportivas.controllers;

import com.puce.sistema_reservas_deportivas.model.ComplejoDeportivo;
import com.puce.sistema_reservas_deportivas.service.ComplejoDeportivoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/complejos")
@CrossOrigin(origins = "*")
public class ComplejoDeportivoController {

    private final ComplejoDeportivoService complejoService;

    public ComplejoDeportivoController(ComplejoDeportivoService complejoService) {
        this.complejoService = complejoService;
    }

    @GetMapping
    public List<ComplejoDeportivo> verTodos() {
        return complejoService.traerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ComplejoDeportivo> verUno(@PathVariable int id) {
        return complejoService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody ComplejoDeportivo complejo) {
        try {
            ComplejoDeportivo nuevo = complejoService.guardar(complejo);
            return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable int id, @RequestBody ComplejoDeportivo complejo) {
        try {
            return complejoService.actualizar(id, complejo)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        if (complejoService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
