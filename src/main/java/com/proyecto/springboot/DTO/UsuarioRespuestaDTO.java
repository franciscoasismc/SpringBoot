package com.proyecto.springboot.DTO;

// ====================================================================
// Transporta datos entre capas sin exponer a la entidad Usuario
// ====================================================================

/* ENDPOINTS QUE LO USAN:
    GET /usuarios/yo
    GET /usuarios
    GET /usuarios/{username}
 */

public class UsuarioRespuestaDTO {

    private String username;
    private String nombre;
    private String apellidos;
    private String email;
    private String roles;

    public UsuarioRespuestaDTO(String username, String nombre, String apellidos, String email, String roles) {
        this.username = username;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.roles = roles;
    }

    public String getUsername() { return username; }

    public void setUsername(String username) { this.username = username; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidos() { return apellidos; }

    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public String getRoles() { return roles; }

    public void setRoles(String roles) { this.roles = roles; }
}