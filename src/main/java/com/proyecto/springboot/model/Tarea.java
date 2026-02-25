package com.proyecto.springboot.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

// ====================================================================
// Clase/Entidad Tarea
// ====================================================================

@Entity
@Table(name="tareas")
public class Tarea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idTarea;

    @Column(nullable = false)
    @NotBlank
    private String nombre;

    @Column
    private String descripcion;

    @Column(nullable = false)
    private boolean estado = false;

    @FutureOrPresent(message = "La fecha fin no puede ser anterior a hoy")
    private LocalDateTime fechaFin;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "username", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idDireccion", nullable = false)
    private Direccion direccion;


    public Tarea(){}

    public Tarea(String nombre, String descripcion, boolean estado, LocalDateTime fechaFin, Usuario usuario, Direccion direccion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
        this.fechaFin = fechaFin;
        this.usuario = usuario;
        this.direccion = direccion;
    }


    public long getIdTarea() { return idTarea; }

    public void setIdTarea(long idTarea) { this.idTarea = idTarea; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }

    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public boolean isEstado() { return estado; }

    public void setEstado(boolean estado) { this.estado = estado; }

    public LocalDateTime getFechaFin() { return fechaFin; }

    public void setFechaFin(LocalDateTime fechaFin) { this.fechaFin = fechaFin; }

    public Usuario getUsuario() { return usuario; }

    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public Direccion getDireccion() { return direccion; }

    public void setDireccion(Direccion direccion) { this.direccion = direccion; }
}