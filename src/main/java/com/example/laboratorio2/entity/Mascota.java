package com.example.laboratorio2.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "mascota")
@Getter
@Setter
public class Mascota {
    @Id
    @Column(name = "nombre")
    private String nombre;

    @Column(name = "especie")
    private String especie;

    @Column(name = "raza")
    private String raza;

    @Column(name = "nombre_dueno")
    private int nombre_dueno;

    @Column(name = "telefono")
    private int telefono;

    @Column(name = "estado")
    private String estado;

    @ManyToOne
    @JoinColumn(name = "idmascota", nullable = false)

    private Mascota mascota;
}

