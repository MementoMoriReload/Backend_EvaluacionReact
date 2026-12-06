package com.example.acceso_service.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TipoMovimiento {
    ADENTRO(Estado.DENTRO, "Entrada"),
    AFUERA(Estado.FUERA, "Salida");

    private final Estado estado;
    private final String etiqueta;

}
