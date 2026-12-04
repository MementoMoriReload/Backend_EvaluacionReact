package com.example.acceso_service.DTO;

import com.example.acceso_service.model.Estado;

public record PersonaResponse(
        String nomPersona,
        String rut,
        Estado estado,
        String hora,
        boolean visitante
) {}
