package com.gymmanager.service;

import com.gymmanager.model.Entrenador;
import com.gymmanager.repository.EntrenadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EntrenadorService {

    private final EntrenadorRepository repository;

    public EntrenadorService(EntrenadorRepository repository) {
        this.repository = repository;
    }

    public Entrenador crear(Entrenador e) {
        return repository.save(e);
    }

    public List<Entrenador> listar() {
        return repository.findAll();
    }

    public Entrenador actualizar(Long id, Entrenador nuevo) {
        Entrenador e = repository.findById(id).orElseThrow();
        e.setNombre(nuevo.getNombre());
        e.setIdentificacion(nuevo.getIdentificacion());
        e.setEspecialidad(nuevo.getEspecialidad());
        return repository.save(e);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
