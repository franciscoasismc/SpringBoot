package com.proyecto.springboot.repository;

import com.proyecto.springboot.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

//===================================================================
// Acceso a la base de datos (lee, guarda, actualiza y borra datos).
//===================================================================

@Repository
public interface TareaRepository extends JpaRepository<Tarea, Long>, JpaSpecificationExecutor<Tarea> {

    Optional<Tarea> findByNombre(String nombre);
    List<Tarea> findByUsuarioUsername(String username);
}