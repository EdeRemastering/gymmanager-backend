package com.gymmanager.service;

import com.gymmanager.model.Pago;
import com.gymmanager.repository.PagoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PagoService {

    private final PagoRepository repository;

    public PagoService(PagoRepository repository) {
        this.repository = repository;
    }

    public Pago crear(Pago p) {
        return repository.save(p);
    }

    public List<Pago> listar() {
        return repository.findAll();
    }

    public List<Pago> listarPorCliente(Long clienteId) {
        return repository.findByClienteId(clienteId);
    }

    public List<Pago> listarPorEstado(Pago.EstadoPago estado) {
        return repository.findByEstado(estado);
    }

    public Pago actualizar(Long id, Pago nuevo) {
        Pago p = repository.findById(id).orElseThrow();
        p.setFechaPago(nuevo.getFechaPago());
        p.setMonto(nuevo.getMonto());
        p.setEstado(nuevo.getEstado());
        return repository.save(p);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}