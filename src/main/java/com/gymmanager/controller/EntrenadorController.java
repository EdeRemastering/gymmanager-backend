package com.gymmanager.controller;

import com.gymmanager.model.Entrenador;
import com.gymmanager.service.EntrenadorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/entrenadores")
@CrossOrigin(origins = "http://localhost:3000")
public class EntrenadorController {

    private final EntrenadorService service;

    public EntrenadorController(EntrenadorService service) {
        this.service = service;
    }

    // Crear entrenador
    @PostMapping
    public Entrenador crear(@RequestBody Entrenador entrenador) {
        return service.crear(entrenador);
    }

    // Listar entrenadores
    @GetMapping
    public List<Entrenador> listar() {
        return service.listar();
    }

    // Actualizar entrenador
    @PutMapping("/{id}")
    public Entrenador actualizar(@PathVariable Long id, @RequestBody Entrenador entrenador) {
        return service.actualizar(id, entrenador);
    }

    // Eliminar entrenador
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}