package com.idat.jwt.ProyectoJWT.dto;

import com.idat.jwt.ProyectoJWT.entity.Alumno;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AlumnoResponse {

    private Long id;
    private String nombre;
    private String apellido;
    private String nombreCompleto;
    private String codigo;
    private String email;
    private BigDecimal nota;
    private String estadoNota;

    public String gerNombreCompleto() {
        return this.nombre + " " + this.apellido;
    }

    public String gerEstadoNota() {
        if( nota == null ){
            return "Sin calificar";
        }
        if( nota.compareTo(BigDecimal.valueOf(10) ) >= 0 ){
            return "Aprobado";
        }
        return "Desaprobado";
    }


}
