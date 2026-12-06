package com.example.acceso_service.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.acceso_service.DTO.MovimientoRequest;
import com.example.acceso_service.DTO.MovimientoResponse;
import com.example.acceso_service.service.MovimientoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Tag(name = "Movimiento", description = "Registro de entradas y salidas")
@RestController
@RequestMapping("/api/v1/movimiento")
public class MovimientoController {
    private final MovimientoService service;

    @Operation(summary = "Registrar la entrada o salida de una persona en un edificio")
    @PostMapping
    public MovimientoResponse registrar(@Valid @RequestBody MovimientoRequest dto) {
        return service.registrar(dto);
    }
}