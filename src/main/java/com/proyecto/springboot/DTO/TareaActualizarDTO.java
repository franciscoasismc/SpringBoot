package com.proyecto.springboot.DTO;

import java.time.LocalDateTime;

// ====================================================================
// Transporta datos entre capas sin exponer a la entidad Tarea
// ====================================================================

public class TareaActualizarDTO {

    private String nombre;
    private String descripcion;
    private boolean estado;
    private LocalDateTime fechaFin;
    private long idDireccion;

    public TareaActualizarDTO(String nombre, String descripcion, boolean estado, LocalDateTime fechaFin, long idDireccion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
        this.fechaFin = fechaFin;
        this.idDireccion = idDireccion;
    }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }

    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public boolean isEstado() { return estado; }

    public void setEstado(boolean estado) { this.estado = estado; }

    public LocalDateTime getFechaFin() { return fechaFin; }

    public void setFechaFin(LocalDateTime fechaFin) { this.fechaFin = fechaFin; }

    public long getIdDireccion() { return idDireccion; }

    public void setIdDireccion(long idDireccion) { this.idDireccion = idDireccion; }
}