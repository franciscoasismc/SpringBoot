package com.proyecto.springboot.DTO;

import java.time.LocalDateTime;

// ====================================================================
// Transporta datos entre capas sin exponer a la entidad Tarea
// ====================================================================

/* ENDPOINTS QUE LO USAN:
    GET 	/usuarios/{username}/tareas
    GET 	/tareas
 */

public class TareaRespuestaDTO {

    private long idTarea;
    private String nombre;
    private String descripcion;
    private boolean estado;
    private LocalDateTime fechaFin;
    private long idDireccion;

    public TareaRespuestaDTO(long idTarea, String nombre, String descripcion, boolean estado, LocalDateTime fechaFin, long idDireccion) {
        this.idTarea = idTarea;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
        this.fechaFin = fechaFin;
        this.idDireccion = idDireccion;
    }

    public long getIdTarea() {
        return idTarea;
    }

    public void setIdTarea(long idTarea) {
        this.idTarea = idTarea;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDateTime fechaFin) {
        this.fechaFin = fechaFin;
    }

    public long getIdDireccion() {
        return idDireccion;
    }

    public void setIdDireccion(long idDireccion) {
        this.idDireccion = idDireccion;
    }
}