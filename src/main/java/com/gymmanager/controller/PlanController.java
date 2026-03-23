package com.gymmanager.controller;

import com.gymmanager.model.Plan;
import com.gymmanager.service.PlanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/planes")
@CrossOrigin(origins = "http://localhost:3000")
public class PlanController {

    private final PlanService service;

    public PlanController(PlanService service) {
        this.service = service;
    }

    // Crear plan
    @PostMapping
    public Plan crear(@RequestBody Plan plan) {
        return service.crear(plan);
    }

    // Listar plans
    @GetMapping
    public List<Plan> listar() {
        return service.listar();
    }

    // Actualizar plan
    @PutMapping("/{id}")
    public Plan actualizar(@PathVariable Long id, @RequestBody Plan plan) {
        return service.actualizar(id, plan);
    }

    // Eliminar plan
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
