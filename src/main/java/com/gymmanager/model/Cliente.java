package com.gymmanager.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Cliente extends Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "plan_id")
    private Plan plan;

    @ManyToOne
    @JoinColumn(name = "entrenador_id")
    private Entrenador entrenador;

    public Cliente() {}

    public Cliente(String nombre, String identificacion, Plan plan, Entrenador entrenador) {
        super(nombre, identificacion);
        this.plan = plan;
        this.entrenador = entrenador;
    }

    @Override
    public String mostrarInfo() {
        return "Cliente: " + nombre + " - Plan: " + (plan != null ? plan.getNombre() : "Sin plan") + " - Entrenador: " + (entrenador != null ? entrenador.getNombre() : "Sin entrenador");
    }
}
