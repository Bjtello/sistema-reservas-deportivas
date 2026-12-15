package com.puce.sistema_reservas_deportivas.controllers;

import com.puce.sistema_reservas_deportivas.models.Cancha;
import com.puce.sistema_reservas_deportivas.services.CanchaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/canchas")
public class CanchaController {

    private CanchaService canchaService;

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


    @PostMapping
    public ResponseEntity<Cancha> guardar(@RequestBody Cancha cancha) {
        Cancha nueva = canchaService.guardar(cancha);
        return new ResponseEntity<>(nueva, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        if (canchaService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
