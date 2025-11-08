package com.idat.jwt.ProyectoJWT.controller;


import com.idat.jwt.ProyectoJWT.dto.AlumnoResponse;
import com.idat.jwt.ProyectoJWT.entity.Alumno;
import com.idat.jwt.ProyectoJWT.repository.AlumnoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/alumnos")
@RequiredArgsConstructor
public class AlumnosController {

    @Autowired
    AlumnoRepository alumnoRepository;

    @GetMapping
    public ResponseEntity<List<AlumnoResponse>> getAlumnos(){
        List<AlumnoResponse> alumnos = alumnoRepository.findAll()
                .stream()
                .map(this::convertirAResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(alumnos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlumnoResponse> obtenerPorId(@PathVariable Long id) {
        return alumnoRepository.findById(id)
                .map(alumno -> ResponseEntity.ok(convertirAResponse(alumno)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<AlumnoResponse> obtenerPorCodigo(@PathVariable String codigo) {
        return alumnoRepository.findByCodigo(codigo)
                .map(alumno -> ResponseEntity.ok(convertirAResponse(alumno)))
                .orElse(ResponseEntity.notFound().build());
    }


    private AlumnoResponse convertirAResponse(Alumno alumno){
        AlumnoResponse response = AlumnoResponse.builder()
                .id(alumno.getId())
                .nombre(alumno.getNombre())
                .apellido(alumno.getApellido())
                .codigo(alumno.getCodigo())
                .email(alumno.getEmail())
                .nota(alumno.getNota())
                .build();

        response.setNombreCompleto(response.getNombreCompleto());
        response.setEstadoNota(response.getEstadoNota());

        return response;
    }

}
