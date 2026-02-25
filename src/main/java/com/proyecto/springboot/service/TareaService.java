package com.proyecto.springboot.service;

import com.proyecto.springboot.DTO.*;
import com.proyecto.springboot.model.*;
import com.proyecto.springboot.repository.*;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// ================================
//  Gestiona la lógica de negocio
// ================================

@Service
@Transactional
public class TareaService {

    private final TareaRepository tareaRepository;
    private final UsuarioRepository usuarioRepository;
    private final DireccionRepository direccionRepository;

    public TareaService(TareaRepository tareaRepository,
                        UsuarioRepository usuarioRepository,
                        DireccionRepository direccionRepository) {
        this.tareaRepository = tareaRepository;
        this.usuarioRepository = usuarioRepository;
        this.direccionRepository = direccionRepository;
    }


    public TareaRespuestaDTO registrarTareaPropia(Authentication authentication, TareaRegistrarDTO dto) {
        String username = authentication.getName();

        validarNombre(dto.getNombre());
        validarFecha(dto.getFechaFin());

        Usuario usuario = usuarioRepository.findById(username).orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        Direccion direccion = direccionRepository.findById(dto.getIdDireccion()).orElseThrow(() -> new IllegalArgumentException("Dirección no encontrada"));

        Tarea tarea = new Tarea();
        tarea.setNombre(dto.getNombre());
        tarea.setDescripcion(dto.getDescripcion());
        tarea.setFechaFin(dto.getFechaFin());
        tarea.setEstado(false);
        tarea.setUsuario(usuario);
        tarea.setDireccion(direccion);

        return mapToDTO(tareaRepository.save(tarea));
    }


    public Page<TareaRespuestaDTO> listarTareasPropias(Authentication authentication, Boolean estado, String nombre,
                                                       Pageable pageable) {

        String username = authentication.getName();
        boolean esAdmin = esAdmin(authentication);

        Specification<Tarea> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (!esAdmin) {predicates.add(cb.equal(root.get("usuario").get("username"), username)); }
            if (estado != null) {predicates.add(cb.equal(root.get("estado"), estado));}
            if (nombre != null && !nombre.isBlank()) {predicates.add(cb.like(cb.lower(root.get("nombre")), "%" + nombre.toLowerCase() + "%"));}

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return tareaRepository.findAll(spec, pageable).map(this::mapToDTO);
    }


    public TareaRespuestaDTO actualizarTareaPropia(Long id, Authentication authentication, TareaActualizarDTO dto) {

        String username = authentication.getName();
        boolean esAdmin = esAdmin(authentication);

        Tarea tarea = tareaRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Tarea no encontrada"));

        if (!esAdmin && !tarea.getUsuario().getUsername().equals(username)) {throw new AccessDeniedException("No autorizado");}

        validarNombre(dto.getNombre());
        validarFecha(dto.getFechaFin());

        Direccion direccion = direccionRepository.findById(dto.getIdDireccion())
                .orElseThrow(() -> new IllegalArgumentException("Dirección no encontrada"));

        tarea.setNombre(dto.getNombre());
        tarea.setDescripcion(dto.getDescripcion());
        tarea.setEstado(dto.isEstado());
        tarea.setFechaFin(dto.getFechaFin());
        tarea.setDireccion(direccion);

        return mapToDTO(tarea);
    }


    public void eliminarTareaPropia(Long id, Authentication authentication) {

        String username = authentication.getName();
        boolean esAdmin = esAdmin(authentication);

        Tarea tarea = tareaRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Tarea no encontrada"));

        if (!esAdmin && !tarea.getUsuario().getUsername().equals(username)) {throw new AccessDeniedException("No autorizado");}

        tareaRepository.delete(tarea);
    }

    // =====================================================
    // Útiles
    // =====================================================
    private void validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {throw new IllegalArgumentException("El nombre no puede ser nulo");}
    }

    private void validarFecha(LocalDateTime fechaFin) {
        if (fechaFin.isBefore(LocalDateTime.now())) {throw new IllegalArgumentException("La fechaFin no puede ser anterior a la fecha actual");}
    }

    private boolean esAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }

    private TareaRespuestaDTO mapToDTO(Tarea tarea) {
        return new TareaRespuestaDTO(
                tarea.getIdTarea(),
                tarea.getNombre(),
                tarea.getDescripcion(),
                tarea.isEstado(),
                tarea.getFechaFin(),
                tarea.getDireccion().getIdDireccion()
        );
    }
}