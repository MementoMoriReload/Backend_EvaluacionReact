package com.example.Edificio.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EdificioUpdateRequest(
        @NotBlank(message = "El nombre del edificio es obligatorio")
        String nomEdificio,

        @NotNull(message = "La cantidad es obligatoria")
        @Min(value = 0, message = "La cantidad no puede ser negativa")
        Integer cantidad
) {}
