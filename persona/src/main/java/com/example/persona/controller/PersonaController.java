package com.example.persona.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.persona.DTO.PersonaRequest;
import com.example.persona.DTO.PersonaResponse;
import com.example.persona.service.PersonaService;

import org.springframework.web.bind.annotation.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;



@RequiredArgsConstructor
@Tag(name = "Persona", description = "Catálogo de Personas")
@RestController
@RequestMapping("/api/v1/persona")
public class PersonaController {

    private final PersonaService service;

    @GetMapping
    public Map<String, List<PersonaResponse>> listar() {
        return service.agruparPorEdificio();
    }

    @GetMapping("/{edificioId}")
    public List<PersonaResponse> listarPorEdificio(@PathVariable String edificioId) {
        return service.porEdificio(edificioId);
    }

    @PutMapping("/{edificioId}/{rut}")
    public PersonaResponse guardar(@PathVariable String edificioId, @PathVariable String rut, @Valid @RequestBody PersonaRequest dto){
        return service.guardar(edificioId, rut, dto);
    }

    @DeleteMapping("/{edificioId}/{rut}")
    public void eliminar(@PathVariable String edificioId, @PathVariable String rut){
        service.eliminar(edificioId, rut);
    }

}
