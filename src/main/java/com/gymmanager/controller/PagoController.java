package com.gymmanager.controller;

import com.gymmanager.model.Pago;
import com.gymmanager.service.PagoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pagos")
@CrossOrigin(origins = "http://localhost:3000")
public class PagoController {

    private final PagoService service;

    public PagoController(PagoService service) {
        this.service = service;
    }

    // Crear pago
    @PostMapping
    public Pago crear(@RequestBody Pago pago) {
        return service.crear(pago);
    }

    // Listar pagos
    @GetMapping
    public List<Pago> listar() {
        return service.listar();
    }

    // Listar pagos por cliente
    @GetMapping("/cliente/{clienteId}")
    public List<Pago> listarPorCliente(@PathVariable Long clienteId) {
        return service.listarPorCliente(clienteId);
    }

    // Listar pagos por estado
    @GetMapping("/estado/{estado}")
    public List<Pago> listarPorEstado(@PathVariable Pago.EstadoPago estado) {
        return service.listarPorEstado(estado);
    }

    // Actualizar pago
    @PutMapping("/{id}")
    public Pago actualizar(@PathVariable Long id, @RequestBody Pago pago) {
        return service.actualizar(id, pago);
    }

    // Eliminar pago
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}