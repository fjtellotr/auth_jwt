package com.idat.jwt.ProyectoJWT.config;

import com.idat.jwt.ProyectoJWT.entity.Alumno;
import com.idat.jwt.ProyectoJWT.entity.Docente;
import com.idat.jwt.ProyectoJWT.repository.AlumnoRepository;
import com.idat.jwt.ProyectoJWT.repository.DocenteRepository;
import com.idat.jwt.ProyectoJWT.util.JwtUtil;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder {
    private final DocenteRepository docenteRepository;
    private final AlumnoRepository alumnoRepository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    public void init() {
        seedDocentes();
        seedAlumnos();
    }

    private void seedDocentes() {
        if(!docenteRepository.existsByUsuario("docente1")) {
            Docente docente1 = new Docente();
            docente1.setNombre("Juan");
            docente1.setApellido("Perez");
            docente1.setUsuario("docente1");
            docente1.setPassword(passwordEncoder.encode("password1"));
            docente1.setEmail("juanperez@ida.pe");
            docenteRepository.save(docente1);
            log.info("Docente 'docente1' creado.");
        }
    }

    private void seedAlumnos() {
        if(alumnoRepository.count() == 0) {
            Alumno alumno1 = new Alumno();
            alumno1.setNombre("Carlos");
            alumno1.setApellido("Lopez");
            alumno1.setCodigo("ALU001");
            alumno1.setEmail("clopez@idat.pe");
            alumno1.setNota(BigDecimal.valueOf(15));
            alumnoRepository.save(alumno1);


            Alumno alumno2 = new Alumno();
            alumno2.setNombre("Maria");
            alumno2.setApellido("Gomez");
            alumno2.setCodigo("ALU002");
            alumno2.setEmail("mgonez@idat.pe");
            alumno2.setNota(BigDecimal.valueOf(8));
            alumnoRepository.save(alumno2);

            Alumno alumno3 = new Alumno();
            alumno3.setNombre("Luis");
            alumno3.setApellido("Ramirez");
            alumno3.setCodigo("ALU003");
            alumno3.setEmail("lramiez@idat.pe");
            alumno3.setNota(BigDecimal.valueOf(0));
            alumnoRepository.save(alumno3);

            Alumno alumno4 = new Alumno();
            alumno4.setNombre("Ana");
            alumno4.setApellido("Torres");
            alumno4.setCodigo("ALU004");
            alumno4.setEmail("atorrez@idat.pe");
            alumno4.setNota(BigDecimal.valueOf(12));
            alumnoRepository.save(alumno4);

        }

    }



}
