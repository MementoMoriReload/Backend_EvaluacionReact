package com.example.Edificio.controller;

import com.example.Edificio.DTO.EdificioResponse;
import com.example.Edificio.service.EdificioService;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@Tag(name = "Edificio", description = "Catálogo de edificios")
@RestController
@RequestMapping("/api/v1/edificio")
public class EdificioController {
    private final EdificioService service;

    @Operation(summary = "Listar edificios")
    @GetMapping
    public List<EdificioResponse> listar() {
        return service.listar();
    }

    @Operation(summary = "Obtener edificio por ID")
    @GetMapping("/{id}")
    public EdificioResponse obtener(@PathVariable String id) {
        return service.obtenerEdificio(id);
    }
}
