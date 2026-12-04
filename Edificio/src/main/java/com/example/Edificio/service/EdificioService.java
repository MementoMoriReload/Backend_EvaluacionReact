package com.example.Edificio.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.Edificio.DTO.EdificioResponse;
import com.example.Edificio.Exception.ApiException;
import com.example.Edificio.repository.EdificioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EdificioService {
    private final EdificioRepository repo;

    public List<EdificioResponse> listar() {
        return repo.findAll(Sort.by("edificioId")).stream()
                .map(e -> new EdificioResponse(e.getEdificioId(), e.getNomEdificio(), e.getCantidad()))
                .toList();
    }

    public EdificioResponse obtenerEdificio(String id) {
        return repo.findById(id)
                .map(e -> new EdificioResponse(e.getEdificioId(), e.getNomEdificio(), e.getCantidad()))
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Edificio no encontrado"));
    }
}
