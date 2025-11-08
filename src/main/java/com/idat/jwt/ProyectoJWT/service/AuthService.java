package com.idat.jwt.ProyectoJWT.service;

import com.idat.jwt.ProyectoJWT.dto.LoginRequest;
import com.idat.jwt.ProyectoJWT.dto.LoginResponse;
import com.idat.jwt.ProyectoJWT.entity.Docente;
import com.idat.jwt.ProyectoJWT.repository.DocenteRepository;
import com.idat.jwt.ProyectoJWT.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final DocenteRepository docenteRepository;
    private final JwtUtil jwtUtil;

    public LoginResponse login(LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsuario(),
                            loginRequest.getPassword()
                    )
            );

            String token = jwtUtil.generateToken(authentication.getName());

            Docente docente = docenteRepository.findByUsuario(loginRequest.getUsuario())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

            long expiresAt = System.currentTimeMillis() + jwtUtil.getExpirationTime();

            return LoginResponse.builder()
                    .token(token)
                    .usuario(docente.getUsuario())
                    .nombre(docente.getNombre() + " " + docente.getApellido())
                    .expiresAt(expiresAt)
                    .build();

        } catch (AuthenticationException e) {
            throw new RuntimeException("Credenciales invalidas");
        }
    }
}
