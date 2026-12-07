package com.example.Edificio.DTO;

import com.example.Edificio.model.Edificio;

public record EdificioResponse(
        String edificioId,
        String nomEdificio,
        int cantidad
) {
    public EdificioResponse(Edificio e) {
        this(e.getEdificioId(), e.getNomEdificio(), e.getCantidad());
    }
}
