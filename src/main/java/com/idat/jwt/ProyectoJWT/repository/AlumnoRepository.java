package com.idat.jwt.ProyectoJWT.repository;

import com.idat.jwt.ProyectoJWT.entity.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AlumnoRepository extends JpaRepository<Alumno, Long> {
    Optional<Alumno> findByCodigo(String codigo);
    boolean existsByCodigo(String codigo);
    List<Alumno> findByNotaIsNull();
}

