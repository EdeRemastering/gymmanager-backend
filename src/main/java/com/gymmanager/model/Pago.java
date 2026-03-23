package com.gymmanager.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "plan_id")
    private Plan plan;

    private LocalDate fechaPago;
    private double monto;

    @Enumerated(EnumType.STRING)
    private EstadoPago estado;

    public enum EstadoPago {
        PENDIENTE, PAGADO
    }

    public Pago() {}

    public Pago(Cliente cliente, Plan plan, LocalDate fechaPago, double monto, EstadoPago estado) {
        this.cliente = cliente;
        this.plan = plan;
        this.fechaPago = fechaPago;
        this.monto = monto;
        this.estado = estado;
    }
}