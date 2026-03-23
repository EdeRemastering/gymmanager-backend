package com.gymmanager.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Entrenador extends Persona{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String especialidad;

    public Entrenador() {}

    public Entrenador(String nombre, String identificacion, String especialidad) {
        super(nombre, identificacion);
        this.especialidad = especialidad;
    }

    @Override
    public String mostrarInfo() {
        return "Entrenador: " + nombre + " - Especialidad: " + especialidad;
    }
}
