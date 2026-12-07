package com.example.Edificio.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.Edificio.DTO.EdificioCreateRequest;
import com.example.Edificio.DTO.EdificioResponse;
import com.example.Edificio.DTO.EdificioUpdateRequest;
import com.example.Edificio.Exception.ApiException;
import com.example.Edificio.model.Edificio;
import com.example.Edificio.repository.EdificioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EdificioService {
    private final EdificioRepository repo;

    public List<EdificioResponse> listar() {
        return repo.findAll(Sort.by("edificioId")).stream()
                .map(EdificioResponse::new)
                .toList();
    }

    public EdificioResponse obtenerEdificio(String id) {
        return new EdificioResponse(findOrThrow(id));
    }

    @Transactional
    public EdificioResponse crear(EdificioCreateRequest dto) {
        String idNorm = normalizeId(dto.edificioId());
        if (idNorm.isEmpty() || idNorm.length() > 10) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "El ID del edificio debe tener entre 1 y 10 caracteres");
        }
        if (repo.existsById(idNorm)) {
            throw new ApiException(HttpStatus.CONFLICT, "El edificio ya existe");
        }
        Edificio nuevo = new Edificio(idNorm, dto.nomEdificio().trim(), 0);
        return new EdificioResponse(repo.save(nuevo));
    }

    @Transactional
    public EdificioResponse actualizar(String id, EdificioUpdateRequest dto) {
        Edificio existente = findOrThrow(id);
        existente.setNomEdificio(dto.nomEdificio().trim());
        return new EdificioResponse(repo.save(existente));
    }

    @Transactional
    public void eliminar(String id) {
        Edificio existente = findOrThrow(id);
        repo.delete(existente);
    }

    private Edificio findOrThrow(String id) {
        return repo.findById(normalizeId(id))
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Edificio no encontrado"));
    }

    private String normalizeId(String id) {
        return id == null ? "" : id.trim().toUpperCase();
    }
}
