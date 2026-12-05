package com.example.acceso_service.DTO;

import com.example.acceso_service.model.Estado;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PersonaRequest(
        @NotBlank(message = "Tienes que agregar un nombre") 
        String nomPersona,
        @NotBlank(message = "Tienes que agregar un RUT") 
        String rut,
        @NotNull(message = "Tienes que indicar el estado")
        Estado estado,
        boolean visitante) {
}
