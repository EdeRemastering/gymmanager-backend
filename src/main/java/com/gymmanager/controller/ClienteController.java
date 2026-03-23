package com.gymmanager.controller;

import com.gymmanager.model.Cliente;
import com.gymmanager.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
@CrossOrigin(origins = "http://localhost:3000")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    // Crear cliente
    @PostMapping
    public Cliente crear(@RequestBody Cliente cliente) {
        return service.crear(cliente);
    }

    // Listar clientes
    @GetMapping
    public List<Cliente> listar() {
        return service.listar();
    }

    // Actualizar cliente
    @PutMapping("/{id}")
    public Cliente actualizar(@PathVariable Long id, @RequestBody Cliente cliente) {
        return service.actualizar(id, cliente);
    }

    // Eliminar cliente
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    // Asignar entrenador a cliente
    @PutMapping("/{clienteId}/entrenador/{entrenadorId}")
    public Cliente asignarEntrenador(@PathVariable Long clienteId, @PathVariable Long entrenadorId) {
        return service.asignarEntrenador(clienteId, entrenadorId);
    }
}
