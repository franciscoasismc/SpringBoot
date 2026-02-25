package com.proyecto.springboot.controller;

import com.proyecto.springboot.DTO.DireccionActualizarDTO;
import com.proyecto.springboot.DTO.DireccionRegistrarDTO;
import com.proyecto.springboot.DTO.DireccionRespuestaDTO;
import com.proyecto.springboot.service.DireccionService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

// ================================
//  Gestiona las peticiones HTTP
// ================================

@RestController
@RequestMapping("/direcciones")
public class DireccionController {

    private final DireccionService direccionService;
    public DireccionController(DireccionService direccionService) {
        this.direccionService = direccionService;
    }


    @PostMapping
    public ResponseEntity<DireccionRespuestaDTO> registrarDireccion(@Valid @RequestBody DireccionRegistrarDTO dto,
                                                                    Authentication authentication) {
        String username = authentication.getName();
        DireccionRespuestaDTO response =  direccionService.registrarDireccionPropia(username, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<Page<DireccionRespuestaDTO>> listarDirecciones(Pageable pageable, Authentication authentication) {
        String username = authentication.getName();
        Page<DireccionRespuestaDTO> page =  direccionService.listarDireccionesPropias(username, pageable);
        return ResponseEntity.ok(page);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DireccionRespuestaDTO> actualizarDireccion(@PathVariable Long id, @Valid @RequestBody
                                                                         DireccionActualizarDTO dto, Authentication authentication) {
        String username = authentication.getName();
        DireccionRespuestaDTO response = direccionService.actualizarDireccionPropia(id, username, dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarDireccion(@PathVariable Long id, Authentication authentication) {
        String username = authentication.getName();
        direccionService.eliminarDireccionPropia(id, username);
        return ResponseEntity.noContent().build();
    }
}