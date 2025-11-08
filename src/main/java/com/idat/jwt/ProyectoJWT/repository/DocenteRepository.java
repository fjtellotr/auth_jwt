package com.idat.jwt.ProyectoJWT.repository;

import com.idat.jwt.ProyectoJWT.entity.Docente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DocenteRepository  extends JpaRepository<Docente, Long> {
    Optional<Docente> findByUsuario(String usuario);
    boolean existsByUsuario(String usuario);
}
