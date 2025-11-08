package com.idat.jwt.ProyectoJWT.controller;


import com.idat.jwt.ProyectoJWT.dto.ActualizarNotaRequest;
import com.idat.jwt.ProyectoJWT.dto.AlumnoResponse;
import com.idat.jwt.ProyectoJWT.entity.Alumno;
import com.idat.jwt.ProyectoJWT.repository.AlumnoRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notas")
@RequiredArgsConstructor
@PreAuthorize("hasRole('DOCENTE')")
public class NotasController {

    private final AlumnoRepository alumnoRepository;

    @PutMapping("/{alumnoId}")
    public ResponseEntity<AlumnoResponse> actualizarNota(
            @PathVariable Long alumnoId,
            @Valid @RequestBody ActualizarNotaRequest request) {

        return alumnoRepository.findById(alumnoId)
                .map(alumno -> {
                    alumno.setNota(request.getNota());
                    Alumno alumnoActualizado = alumnoRepository.save(alumno);
                    return ResponseEntity.ok(convertirAResponse(alumnoActualizado));
                })
                .orElse(ResponseEntity.notFound().build());
    }


    private AlumnoResponse convertirAResponse(Alumno alumno) {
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
