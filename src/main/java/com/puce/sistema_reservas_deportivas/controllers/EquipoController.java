package com.puce.sistema_reservas_deportivas.controllers;

import com.puce.sistema_reservas_deportivas.models.Equipo;
import com.puce.sistema_reservas_deportivas.services.EquipoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipos")
public class EquipoController {

    private EquipoService equipoService;

    public EquipoController(EquipoService equipoService) {
        this.equipoService = equipoService;
    }

    //TRAER TODOS
    @GetMapping
    public List<Equipo> verTodos() {
        return equipoService.traerTodos();
    }

    //TRAER UNO
    @GetMapping("/{id}")
    public ResponseEntity<Equipo> verUno(@PathVariable int id) {
        return equipoService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //GUARDAR
    @PostMapping
    public ResponseEntity<Equipo> guardar(@RequestBody Equipo equipo) {
        Equipo nuevoEquipo = equipoService.guardar(equipo);
        return new ResponseEntity<>(nuevoEquipo, HttpStatus.CREATED);
    }

    //ELIMINAR
    @DeleteMapping("/{id}")
    public ResponseEntity<Equipo> eliminar(@PathVariable int id) {
        if (equipoService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
