package com.proyecto.springboot.controller;

import com.proyecto.springboot.DTO.*;
import com.proyecto.springboot.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

// ================================
//  Gestiona las peticiones HTTP
// ================================

@RestController
public class UsuarioController {

    private final UsuarioService usuarioService;
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }


    // ======================
    //  USER
    // ======================
    @GetMapping("/usuarios/yo")
    public ResponseEntity<UsuarioRespuestaDTO> perfil(Authentication auth) {
        return ResponseEntity.ok(usuarioService.obtenerPropio(auth));
    }

    @PutMapping("/usuarios/yo")
    public ResponseEntity<UsuarioRespuestaDTO> actualizarPropio(Authentication auth,
            @Valid @RequestBody UsuarioActualizarDTO dto) {
        return ResponseEntity.ok(usuarioService.actualizarPropio(auth, dto));
    }

    @DeleteMapping("/usuarios/yo")
    public ResponseEntity<Void> eliminarPropio(Authentication auth) {
        usuarioService.eliminarPropio(auth);
        return ResponseEntity.noContent().build();
    }


    // ======================
    // ADMIN - Usuarios
    // ======================
    @GetMapping("/usuarios")
    public ResponseEntity<Page<UsuarioRespuestaDTO>> listarUsuarios(
            @PageableDefault(size = 10, sort = "username") Pageable pageable,
            @RequestParam(required = false) String nombre) {
        return ResponseEntity.ok(usuarioService.listarTodos(nombre, pageable));
    }

    @GetMapping("/usuarios/{username}")
    public ResponseEntity<UsuarioRespuestaDTO> verUsuario(@PathVariable String username) {
        return ResponseEntity.ok(usuarioService.obtenerPorUsername(username));
    }

    @PutMapping("/usuarios/{username}")
    public ResponseEntity<UsuarioRespuestaDTO> actualizarUsuario(
            @PathVariable String username,
            @Valid @RequestBody UsuarioAdminActualizarDTO dto) {
        return ResponseEntity.ok(usuarioService.actualizarAdmin(username, dto));
    }

    @DeleteMapping("/usuarios/{username}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable String username) {
        usuarioService.eliminarAdmin(username);
        return ResponseEntity.noContent().build();
    }


    // ======================
    // ADMIN - Direcciones
    // ======================
    @GetMapping("/usuarios/{username}/direcciones")
    public ResponseEntity<?> listarDirecciones(@PathVariable String username, Pageable pageable) {
        return ResponseEntity.ok(usuarioService.listarDirecciones(username, pageable));
    }

    @DeleteMapping("/usuarios/{username}/direcciones")
    public ResponseEntity<Void> eliminarDirecciones(@PathVariable String username) {
        usuarioService.eliminarDirecciones(username);
        return ResponseEntity.noContent().build();
    }


    // ======================
    // ADMIN - Tareas
    // ======================
    @GetMapping("/usuarios/{username}/tareas")
    public ResponseEntity<?> listarTareas(@PathVariable String username, Pageable pageable) {
        return ResponseEntity.ok(usuarioService.listarTareas(username, pageable));
    }

    @DeleteMapping("/usuarios/{username}/tareas")
    public ResponseEntity<Void> eliminarTareas(@PathVariable String username) {
        usuarioService.eliminarTareas(username);
        return ResponseEntity.noContent().build();
    }


    // ======================
    // AUTH
    // ======================
    @PostMapping("/auth/registro")
    public ResponseEntity<UsuarioRespuestaDTO> registro(@Valid @RequestBody UsuarioRegistrarDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.registrar(dto));
    }

    @PostMapping("/auth/login")
    public ResponseEntity<UsuarioLoginDTO> login(@RequestBody UsuarioLoginDTO dto) {
        return ResponseEntity.ok(usuarioService.login(dto));
    }
}