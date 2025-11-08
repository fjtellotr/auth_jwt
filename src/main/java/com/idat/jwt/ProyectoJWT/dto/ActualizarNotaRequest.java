package com.idat.jwt.ProyectoJWT.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActualizarNotaRequest {

    @NotNull(message = "La nota es obligatoria")
    @DecimalMin( value = "0.0", message = "La nota debe ser mayor o igual a 0.0" )
    @DecimalMax( value = "20.0", message = "La nota debe ser menor o igual a 20.0" )
    private BigDecimal nota;
}
