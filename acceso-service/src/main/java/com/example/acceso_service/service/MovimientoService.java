package com.example.acceso_service.service;

import org.springframework.stereotype.Service;

import com.example.acceso_service.DTO.MovimientoRequest;
import com.example.acceso_service.DTO.MovimientoResponse;
import com.example.acceso_service.DTO.PersonaRequest;
import com.example.acceso_service.DTO.PersonaResponse;
import com.example.acceso_service.client.EdificioClient;
import com.example.acceso_service.client.PersonaClient;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MovimientoService {
    private final EdificioClient edificios;
    private final PersonaClient personas;

    public MovimientoResponse registrar(MovimientoRequest dto){
        edificios.existe(dto.edificioId());

        PersonaResponse p = personas.guardar(
            dto.edificioId(),
            dto.rut().trim().toUpperCase(),
            new PersonaRequest(dto.nomPersona(), dto.rut(), dto.tipo().getEstado(), dto.visitante()));
        
            return new MovimientoResponse(p.nomPersona() + ": " + dto.tipo().getEtiqueta() + " registrada.", p);
    }

}
