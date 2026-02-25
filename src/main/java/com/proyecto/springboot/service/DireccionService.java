package com.proyecto.springboot.service;

import com.proyecto.springboot.DTO.DireccionActualizarDTO;
import com.proyecto.springboot.DTO.DireccionRegistrarDTO;
import com.proyecto.springboot.DTO.DireccionRespuestaDTO;
import com.proyecto.springboot.model.Direccion;
import com.proyecto.springboot.model.Usuario;
import com.proyecto.springboot.repository.DireccionRepository;
import com.proyecto.springboot.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import java.util.Set;

// ================================
//  Gestiona la lógica de negocio
// ================================

@Service
@Transactional
public class DireccionService {

    private final DireccionRepository direccionRepository;
    private final UsuarioRepository usuarioRepository;

    public DireccionService(DireccionRepository direccionRepository, UsuarioRepository usuarioRepository) {
        this.direccionRepository = direccionRepository;
        this.usuarioRepository = usuarioRepository;
    }


    public DireccionRespuestaDTO registrarDireccionPropia(String username, DireccionRegistrarDTO dto) {
        validarDireccion(dto.getCalle(), dto.getNumero(), dto.getCodPostal(), dto.getMunicipio(), dto.getProvincia());

        Usuario usuario = usuarioRepository.findById(username).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Direccion direccion = new Direccion();
        direccion.setCalle(dto.getCalle());
        direccion.setNumero(dto.getNumero());
        direccion.setCodPostal(dto.getCodPostal());
        direccion.setMunicipio(dto.getMunicipio());
        direccion.setProvincia(dto.getProvincia());
        direccion.setUsuario(usuario);

        direccionRepository.save(direccion);
        return mapToDTO(direccion);
    }


    public Page<DireccionRespuestaDTO> listarDireccionesPropias(String username, Pageable pageable) {
        return direccionRepository.findByUsuarioUsername(username, pageable).map(this::mapToDTO);
    }


    public DireccionRespuestaDTO actualizarDireccionPropia(Long id, String username, DireccionActualizarDTO dto) {
        validarDireccion(dto.getCalle(), dto.getNumero(), dto.getCodPostal(), dto.getMunicipio(), dto.getProvincia());

        Direccion direccion = direccionRepository.findById(id).orElseThrow(() -> new RuntimeException("Dirección no encontrada"));

        if (!direccion.getUsuario().getUsername().equals(username)) {
            throw new AccessDeniedException("No puede modificar esta dirección");
        }

        direccion.setCalle(dto.getCalle());
        direccion.setNumero(dto.getNumero());
        direccion.setCodPostal(dto.getCodPostal());
        direccion.setMunicipio(dto.getMunicipio());
        direccion.setProvincia(dto.getProvincia());
        return mapToDTO(direccion);
    }


    public void eliminarDireccionPropia(Long id, String username) {
        Direccion direccion = direccionRepository.findById(id).orElseThrow(() -> new RuntimeException("Dirección no encontrada"));

        if (!direccion.getUsuario().getUsername().equals(username)) {
            throw new AccessDeniedException("No puede eliminar esta dirección");
        }
        direccionRepository.delete(direccion);
    }


    private static final Set<String> PROVINCIAS_ANDALUCIA = Set.of(
            "Almería", "Cádiz", "Córdoba", "Granada", "Huelva", "Jaén", "Málaga", "Sevilla");

    // VALIDACIONES
    private void validarDireccion(String calle, int numero, String codPostal, String municipio, String provincia) {

        if (calle == null || calle.isBlank()) { throw new IllegalArgumentException("La calle no puede ser nula"); }

        if (numero <= 0) { throw new IllegalArgumentException("El número debe ser mayor que 0");  }

        if (codPostal == null || !codPostal.matches("\\d{5}")) {
            throw new IllegalArgumentException("El código postal debe tener exactamente 5 dígitos");
        }

        if (municipio == null || municipio.isBlank()) { throw new IllegalArgumentException("El municipio no puede ser nulo"); }

        if (provincia == null || !PROVINCIAS_ANDALUCIA.contains(provincia)) {
            throw new IllegalArgumentException("Provincia inválida (debe ser de Andalucía)");
        }
    }


    // MAPPER
    private DireccionRespuestaDTO mapToDTO(Direccion direccion) {
        return new DireccionRespuestaDTO(
                            direccion.getIdDireccion(),
                            direccion.getCalle(),
                            direccion.getNumero(),
                            direccion.getCodPostal(),
                            direccion.getMunicipio(),
                            direccion.getProvincia()
        );
    }
}