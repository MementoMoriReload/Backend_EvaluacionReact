package com.example.persona.DTO;

import com.example.persona.model.Estado;
import com.example.persona.model.Persona;

public record PersonaResponse(
        String nomPersona,
        String rut,
        Estado estado,
        String hora,
        boolean visitante
) {
    public PersonaResponse(Persona p) {
        this(
            p.getNomPersona(),
            p.getRut(),
            p.getEstado(),
            p.getHora(),
            p.isVisitante()
        );
    }
}
