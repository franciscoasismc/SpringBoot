package com.proyecto.springboot.service;

import com.proyecto.springboot.DTO.*;
import com.proyecto.springboot.model.*;
import com.proyecto.springboot.repository.*;
import jakarta.persistence.criteria.Predicate;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.*;

// ================================
//  Gestiona la lógica de negocio
// ================================

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final DireccionRepository direccionRepository;
    private final TareaRepository tareaRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;
    private final AuthenticationManager authenticationManager;

    public UsuarioService(UsuarioRepository usuarioRepository,
                          DireccionRepository direccionRepository,
                          TareaRepository tareaRepository,
                          PasswordEncoder passwordEncoder,
                          TokenService tokenService,
                          AuthenticationManager authenticationManager) {
        this.usuarioRepository = usuarioRepository;
        this.direccionRepository = direccionRepository;
        this.tareaRepository = tareaRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
        this.authenticationManager = authenticationManager;
    }


    // ======================
    // USER
    // ======================
    public UsuarioRespuestaDTO obtenerPropio(Authentication auth) {
        return map(usuarioRepository.findById(auth.getName()).orElseThrow());
    }

    @Transactional // Transacción (se completan todas las operaciones o ninguna)
    public UsuarioRespuestaDTO actualizarPropio(Authentication auth,UsuarioActualizarDTO dto) {
        Usuario user = usuarioRepository.findById(auth.getName()).orElseThrow();
        validarPasswords(dto.getPassword(), dto.getRepitePassword());
        user.setNombre(dto.getNombre());
        user.setApellidos(dto.getApellidos());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        return map(user);
    }

    public void eliminarPropio(Authentication auth) {
        usuarioRepository.deleteById(auth.getName());
    }


    // ======================
    // ADMIN
    // ======================
    public Page<UsuarioRespuestaDTO> listarTodos(String nombre, Pageable pageable) {
        // Consulta dinámica (tabla Usuario, consulta, objeto que permite crear condiciones)
        Specification<Usuario> spec = (root, query, cb) -> {
            // Lista de condiciones dinámicas
            List<Predicate> predicates = new ArrayList<>();
            if (nombre != null && !nombre.isBlank()) {predicates.add(cb.like(cb.lower(root.get("nombre")),"%" + nombre.toLowerCase() + "%"));}
            return cb.and(predicates.toArray(new Predicate[0]));
        };
        // Ejecuta consulta con filtros y paginación, y covierte cada Usuario a UsuarioRespuestaDTO
        return usuarioRepository.findAll(spec, pageable).map(this::map);
    }

    public UsuarioRespuestaDTO obtenerPorUsername(String username) {
        return map(usuarioRepository.findById(username).orElseThrow());
    }

    @Transactional
    public UsuarioRespuestaDTO actualizarAdmin(String username, UsuarioAdminActualizarDTO dto) {
        Usuario user = usuarioRepository.findById(username).orElseThrow();
        user.setNombre(dto.getNombre());
        user.setApellidos(dto.getApellidos());
        user.setEmail(dto.getEmail());
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
        }
        user.setRoles(dto.getRoles());
        return map(user);
    }

    public void eliminarAdmin(String username) {
        usuarioRepository.deleteById(username);
    }


    // ======================
    // Direcciones y tareas
    // ======================
    public Page<Direccion> listarDirecciones(String username, Pageable pageable) {
        return direccionRepository.findByUsuarioUsername(username, pageable);
    }

    @Transactional
    public void eliminarDirecciones(String username) {
        Usuario usuario = usuarioRepository.findById(username).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        usuario.getDirecciones().clear();
    }

    public Page<Tarea> listarTareas(String username, Pageable pageable) {
        return tareaRepository.findAll((root, query, cb) -> cb.equal(root.get("usuario").get("username"), username), pageable);
    }

    @Transactional
    public void eliminarTareas(String username) {
        Usuario usuario = usuarioRepository.findById(username).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        usuario.getTareas().clear();
    }


    // ======================
    // AUTH
    // ======================
    public UsuarioRespuestaDTO registrar(UsuarioRegistrarDTO dto) {
        validarPasswords(dto.getPassword(), dto.getRepitePassword());
        Usuario user = new Usuario();
        user.setUsername(dto.getUsername());
        user.setNombre(dto.getNombre());
        user.setApellidos(dto.getApellidos());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRoles(dto.getRoles() == null ? "ROLE_USER" : dto.getRoles());
        return map(usuarioRepository.save(user));
    }

    public UsuarioLoginDTO login(UsuarioLoginDTO dto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getUsername(),dto.getPassword())
        );
        String token = tokenService.generateToken(authentication);
        return new UsuarioLoginDTO(token, dto.getUsername(), null);
    }


    // ======================
    // Útiles
    // ======================
    private void validarPasswords(String p1, String p2) {
        if (p1 == null || !p1.equals(p2)) {throw new IllegalArgumentException("Las passwords no coinciden"); }
    }

    // Convierte la entidad Usuario en un DTO UsuarioRespuestaDTO
    private UsuarioRespuestaDTO map(Usuario u) {
        return new UsuarioRespuestaDTO(u.getUsername(), u.getNombre(), u.getApellidos(), u.getEmail(), u.getRoles());
    }
}