package com.puce.sistema_reservas_deportivas.controllers;

import com.puce.sistema_reservas_deportivas.model.Cancha;
import com.puce.sistema_reservas_deportivas.service.CanchaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/canchas")
@CrossOrigin(origins = "*")
public class CanchaController {

    private final CanchaService canchaService;

    public CanchaController(CanchaService canchaService) {
        this.canchaService = canchaService;
    }

    @GetMapping
    public List<Cancha> verTodos() {
        return canchaService.traerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cancha> verUno(@PathVariable int id) {
        return canchaService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/complejo/{complejoId}")
    public List<Cancha> verPorComplejo(@PathVariable int complejoId) {
        return canchaService.traerPorComplejo(complejoId);
    }

    @GetMapping("/disponibles")
    public List<Cancha> verDisponibles() {
        return canchaService.traerDisponibles();
    }

    @PostMapping
    public ResponseEntity<Cancha> guardar(@RequestBody Cancha cancha) {
        Cancha nueva = canchaService.guardar(cancha);
        return new ResponseEntity<>(nueva, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cancha> actualizar(@PathVariable int id, @RequestBody Cancha cancha) {
        return canchaService.actualizar(id, cancha)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        if (canchaService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
