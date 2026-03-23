package com.gymmanager.service;

import com.gymmanager.model.Cliente;
import com.gymmanager.model.Entrenador;
import com.gymmanager.repository.ClienteRepository;
import com.gymmanager.repository.EntrenadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;
    private final EntrenadorRepository entrenadorRepository;

    public ClienteService(ClienteRepository repository, EntrenadorRepository entrenadorRepository) {
        this.repository = repository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public Cliente crear(Cliente c) {
        return repository.save(c);
    }

    public List<Cliente> listar() {
        return repository.findAll();
    }

    public Cliente actualizar(Long id, Cliente nuevo) {
        Cliente c = repository.findById(id).orElseThrow();
        c.setNombre(nuevo.getNombre());
        c.setIdentificacion(nuevo.getIdentificacion());
        c.setPlan(nuevo.getPlan());
        c.setEntrenador(nuevo.getEntrenador());
        return repository.save(c);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public Cliente asignarEntrenador(Long clienteId, Long entrenadorId) {
        Cliente cliente = repository.findById(clienteId).orElseThrow();
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId).orElseThrow();
        cliente.setEntrenador(entrenador);
        return repository.save(cliente);
    }
}
