package com.puce.sistema_reservas_deportivas.controllers;

import com.puce.sistema_reservas_deportivas.models.Campeonato;
import com.puce.sistema_reservas_deportivas.services.CampeonatoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/campeonatos")
public class CampeonatoController {

    private CampeonatoService campeonatoService;

    public CampeonatoController(CampeonatoService campeonatoService) {
        this.campeonatoService = campeonatoService;
    }

    //TRAER TODOS
    @GetMapping
    public List<Campeonato> verTodos() {
        return campeonatoService.traerTodos();
    }

    //TRAER UNO
    @GetMapping("/{id}")
    public ResponseEntity<Campeonato> verUno(@PathVariable int id) {
        return campeonatoService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //GUARADR
    @PostMapping
    public ResponseEntity<Campeonato> guardar(@RequestBody Campeonato campeonato) {
        Campeonato nuevoCampeonato = campeonatoService.guardar(campeonato);
        return new ResponseEntity<>(nuevoCampeonato, HttpStatus.CREATED);
    }


    //ELIMINAR
    @DeleteMapping("/{id}")
    public ResponseEntity<Campeonato> eliminar(@PathVariable int id) {
        if (campeonatoService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
