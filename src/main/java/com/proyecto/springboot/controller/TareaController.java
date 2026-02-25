package com.proyecto.springboot.controller;

import com.proyecto.springboot.DTO.TareaActualizarDTO;
import com.proyecto.springboot.DTO.TareaRegistrarDTO;
import com.proyecto.springboot.DTO.TareaRespuestaDTO;
import com.proyecto.springboot.service.TareaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

// ================================
//  Gestiona las peticiones HTTP
// ================================

@RestController
@RequestMapping("/tareas")
public class TareaController {

    private final TareaService tareaService;
    public TareaController(TareaService tareaService) {
        this.tareaService = tareaService;
    }


    @PostMapping
    public ResponseEntity<TareaRespuestaDTO> registrarTarea(
            @Valid @RequestBody TareaRegistrarDTO dto,
            Authentication authentication) {
        TareaRespuestaDTO response = tareaService.registrarTareaPropia(authentication, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<Page<TareaRespuestaDTO>> listarTareas(
            @PageableDefault(size = 10, sort = "idTarea") Pageable pageable,
            @RequestParam(required = false) Boolean estado,
            @RequestParam(required = false) String nombre,
            Authentication authentication) {
            Page<TareaRespuestaDTO> page =  tareaService.listarTareasPropias(authentication, estado, nombre, pageable);
            return ResponseEntity.ok(page);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TareaRespuestaDTO> actualizarTarea(
            @PathVariable Long id,
            @Valid @RequestBody TareaActualizarDTO dto,
            Authentication authentication) {
        TareaRespuestaDTO response = tareaService.actualizarTareaPropia(id, authentication, dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTarea(@PathVariable Long id, Authentication authentication) {
        tareaService.eliminarTareaPropia(id, authentication);
        return ResponseEntity.noContent().build();
    }
}