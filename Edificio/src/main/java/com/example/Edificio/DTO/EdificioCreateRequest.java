package com.example.Edificio.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EdificioCreateRequest(
        @NotBlank(message = "El ID del edificio es obligatorio")
        @Size(max = 10, message = "El ID del edificio no puede superar los 10 caracteres")
        String edificioId,

        @NotBlank(message = "El nombre del edificio es obligatorio")
        String nomEdificio
) {}
