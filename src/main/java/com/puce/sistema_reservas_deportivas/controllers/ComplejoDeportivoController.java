package com.puce.sistema_reservas_deportivas.controllers;

import com.puce.sistema_reservas_deportivas.models.ComplejoDeportivo;
import com.puce.sistema_reservas_deportivas.services.ComplejoDeportivoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/complejos")
@CrossOrigin(origins = "*")
public class ComplejoDeportivoController {

    private final ComplejoDeportivoService complejoDeportivoService;

    public ComplejoDeportivoController(ComplejoDeportivoService complejoService) {
        this.complejoDeportivoService = complejoService;
    }

    @GetMapping
    public List<ComplejoDeportivo> verTodos() {
        return complejoDeportivoService.traerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ComplejoDeportivo> verUno(@PathVariable int id) {
        return complejoDeportivoService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ComplejoDeportivo> guardar(@RequestBody ComplejoDeportivo complejo) {
        ComplejoDeportivo nuevo = complejoDeportivoService.guardar(complejo);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED)
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ComplejoDeportivo> eliminar(@PathVariable int id) {
        if (complejoDeportivoService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
