package com.itsqmet.evaluacionfinal.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity

public class Instalacion {

    @Id // <--- ESTO ES LO QUE FALTA
    @GeneratedValue(strategy = GenerationType.IDENTITY) // <--- ESTO TAMBIÉN
    private Long id;

    private String nombre;
    private int capacidad;
    private String descripcion;


    public Instalacion() {}


    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
}