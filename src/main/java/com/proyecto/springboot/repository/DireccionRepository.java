package com.proyecto.springboot.repository;

import com.proyecto.springboot.model.Direccion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//===================================================================
// Acceso a la base de datos (lee, guarda, actualiza y borra datos).
//===================================================================

@Repository
public interface DireccionRepository extends JpaRepository<Direccion, Long> {
    Page<Direccion> findByUsuarioUsername(String username, Pageable pageable);
}