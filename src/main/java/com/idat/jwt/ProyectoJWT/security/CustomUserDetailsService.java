package com.idat.jwt.ProyectoJWT.security;

import com.idat.jwt.ProyectoJWT.entity.Docente;
import com.idat.jwt.ProyectoJWT.repository.DocenteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService  implements UserDetailsService {

    private final DocenteRepository docenteRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Docente docente = docenteRepository.findByUsuario(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        return User.builder()
                .username(docente.getUsuario())
                .password(docente.getPassword())
                .authorities(Collections.singletonList( new SimpleGrantedAuthority("ROLE_DOCENTE")))
                .build();
    }
}
