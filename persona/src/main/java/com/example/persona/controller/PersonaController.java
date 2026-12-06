package com.example.persona.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.persona.DTO.PersonaRequest;
import com.example.persona.DTO.PersonaResponse;
import com.example.persona.service.PersonaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Tag(name = "Persona", description = "Catálogo de Personas")
@RestController
@RequestMapping("/api/v1/persona")
public class PersonaController {

    private final PersonaService service;

    @Operation(summary = "Listar las personas de todos los edificios, agrupadas por edificio")
    @GetMapping
    public Map<String, List<PersonaResponse>> listar() {
        return service.agruparPorEdificio();
    }

    @Operation(summary = "Listar las personas de un edificio")
    @GetMapping("/{edificioId}")
    public List<PersonaResponse> listarPorEdificio(@PathVariable String edificioId) {
        return service.porEdificio(edificioId);
    }

    @Operation(summary = "Crear o actualizar una persona de un edificio por su RUT")
    @PutMapping("/{edificioId}/{rut}")
    public PersonaResponse guardar(@PathVariable String edificioId, @PathVariable String rut, @Valid @RequestBody PersonaRequest dto) {
        return service.guardar(edificioId, rut, dto);
    }

    @Operation(summary = "Eliminar una persona de un edificio por su RUT")
    @DeleteMapping("/{edificioId}/{rut}")
    public void eliminar(@PathVariable String edificioId, @PathVariable String rut) {
        service.eliminar(edificioId, rut);
    }
}