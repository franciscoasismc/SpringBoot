package com.proyecto.springboot.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

// ====================================================================
// Clase/Entidad Direccion
// ====================================================================

@Entity
@Table(name = "direcciones")
public class Direccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idDireccion;

    @Column(nullable = false)
    @NotBlank
    private String calle;

    @Column(nullable = false)
    @Positive
    private int numero;

    @Column(nullable = false, length = 5)
    @NotBlank
    @Pattern(regexp = "^[0-9]{5}$", message = "El código postal debe tener 5 dígitos")
    private String codPostal;

    @Column(nullable = false)
    @NotBlank
    private String municipio;

    @Column(nullable = false)
    @NotBlank
    private String provincia;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "username", nullable = false)
    private Usuario usuario;

    @OneToMany(mappedBy = "direccion", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Tarea> tareas = new ArrayList<>();


    public Direccion() {}

    public Direccion(String calle, int numero, String codPostal, String municipio, String provincia, Usuario usuario) {
        this.calle = calle;
        this.numero = numero;
        this.codPostal = codPostal;
        this.municipio = municipio;
        this.provincia = provincia;
        this.usuario = usuario;
    }


    public long getIdDireccion() {
        return idDireccion;
    }

    public void setIdDireccion(long idDireccion) {
        this.idDireccion = idDireccion;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public int getNumero() { return numero;  }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getCodPostal() {
        return codPostal;
    }

    public void setCodPostal(String codPostal) {
        this.codPostal = codPostal;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<Tarea> getTareas() { return tareas; }

    public void setTareas(List<Tarea> tareas) { this.tareas = tareas; }


    public void anadirTarea(Tarea tarea) {
        tareas.add(tarea);
        tarea.setDireccion(this);
    }

    public void eliminarTarea(Tarea tarea) {
        tareas.remove(tarea);
        tarea.setDireccion(null);
    }
}