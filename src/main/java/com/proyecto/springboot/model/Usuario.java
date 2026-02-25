package com.proyecto.springboot.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

// ====================================================================
// Clase/Entidad Usuario
// ====================================================================

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @NotBlank
    @Size(min = 5, max = 20, message = "El usuario debe tener entre 5 y 20 caracteres")
    private String username;

    @Column(nullable = false)
    @NotBlank
    private String nombre;

    @Column
    private String apellidos;

    @Column(nullable = false, unique = true)
    @NotBlank
    @Email
    private String email;

    @Column(nullable = false, length = 100)
    @NotBlank
    @Size(min = 5, message = "La contraseña debe tener al menos 5 caracteres")
    private String password;

    @Transient
    private String repitePassword;

    @Column(nullable = false)
    private String roles = "USER";

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Direccion> direcciones = new ArrayList<>();

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Tarea> tareas = new ArrayList<>();


    public Usuario(){}

    public Usuario(String username, String nombre, String apellidos, String email, String password, String roles) {
        this.username = username;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.password = password;
        this.roles = (roles == null || roles.isBlank()) ? "USER" : roles.toUpperCase();
    }


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRepitePassword() {
        return repitePassword;
    }

    public void setRepitePassword(String repitePassword) {
        this.repitePassword = repitePassword;
    }

    public String getRoles() {
        return roles;
    }

    public void setRoles(String roles) {
        this.roles = (roles == null || roles.isBlank()) ? "USER" : roles.toUpperCase();
    }

    public List<Direccion> getDirecciones() { return direcciones; }

    public void setDirecciones(List<Direccion> direcciones) { this.direcciones = direcciones; }

    public List<Tarea> getTareas() { return tareas; }

    public void setTareas(List<Tarea> tareas) { this.tareas = tareas; }


    @AssertTrue(message = "Las contraseñas no coinciden")
    public boolean passwordsCoinciden() {
        if (repitePassword == null) return true;
        return repitePassword.equals(password);
    }


    public void anadirDireccion(Direccion direccion) {
        direcciones.add(direccion);
        direccion.setUsuario(this);
    }

    public void eliminarDireccion(Direccion direccion) {
        direcciones.remove(direccion);
        direccion.setUsuario(null);
    }

    public void anadirTarea(Tarea tarea) {
        tareas.add(tarea);
        tarea.setUsuario(this);
    }

    public void eliminarTarea(Tarea tarea) {
        tareas.remove(tarea);
        tarea.setUsuario(null);
    }
}