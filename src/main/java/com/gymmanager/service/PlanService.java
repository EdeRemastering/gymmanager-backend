package com.gymmanager.service;

import com.gymmanager.model.Plan;
import com.gymmanager.repository.PlanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanService {

    private final PlanRepository repository;

    protected PlanService(PlanRepository repository) {
        this.repository = repository;
    }

    public Plan crear(Plan p) {
        return repository.save(p);
    }

    public List<Plan> listar() {
        return repository.findAll();
    }

    public Plan actualizar(Long id, Plan nuevo) {
        Plan p = repository.findById(id).orElseThrow();
        p.setNombre(nuevo.getNombre());
        p.setPrecio(nuevo.getPrecio());
        return repository.save(p);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

}
