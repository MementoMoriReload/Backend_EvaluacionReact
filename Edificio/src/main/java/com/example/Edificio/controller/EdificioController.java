package com.example.Edificio.controller;

import com.example.Edificio.DTO.EdificioCreateRequest;
import com.example.Edificio.DTO.EdificioResponse;
import com.example.Edificio.DTO.EdificioUpdateRequest;
import com.example.Edificio.service.EdificioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    @Operation(summary = "Crear un edificio")
    @PostMapping
    public ResponseEntity<EdificioResponse> crear(@Valid @RequestBody EdificioCreateRequest dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(dto));
    }

    @Operation(summary = "Actualizar un edificio por ID")
    @PutMapping("/{id}")
    public EdificioResponse actualizar(@PathVariable String id, @Valid @RequestBody EdificioUpdateRequest dto) {
        return service.actualizar(id, dto);
    }

    @Operation(summary = "Eliminar un edificio por ID")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable String id) {
        service.eliminar(id);
    }
}
