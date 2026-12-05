package com.example.persona.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.persona.DTO.PersonaRequest;
import com.example.persona.DTO.PersonaResponse;
import com.example.persona.service.PersonaService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import org.springframework.http.HttpStatus;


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

    @Transactional
    @PutMapping("/{edificioId}/{rut}")
    public PersonaResponse guardar(@PathVariable String edificioId, @PathVariable String rut, @Valid @RequestBody PersonaRequest dto){
        return service.guardar(edificioId, rut, dto);
    }

    @DeleteMapping("/{edificio}/{rut}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable String edificioId, @PathVariable String rut){
        service.eliminar(edificioId, rut);
    }

}
