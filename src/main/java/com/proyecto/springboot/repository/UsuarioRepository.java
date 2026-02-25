package com.proyecto.springboot.repository;

import com.proyecto.springboot.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.Optional;

//===================================================================
// Acceso a la base de datos (lee, guarda, actualiza y borra datos).
//===================================================================

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, String>, JpaSpecificationExecutor<Usuario> {
    Optional<Usuario> findByUsername(String username);
}