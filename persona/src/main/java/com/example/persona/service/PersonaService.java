package com.example.persona.service;

import java.lang.invoke.StringConcatFactory;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.persona.DTO.PersonaRequest;
import com.example.persona.DTO.PersonaResponse;
import com.example.persona.Exception.ApiException;
import com.example.persona.model.Persona;
import com.example.persona.repository.PersonaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PersonaService {

    private static final ZoneId CHILE = ZoneId.of("America/Santiago");
    private static final DateTimeFormatter HH_MM = DateTimeFormatter.ofPattern("HH:mm");
    private final PersonaRepository repo;

    public Map<String, List<PersonaResponse>> agruparPorEdificio() {
        return repo.findAllByOrderByEdificioIdAscPersonaIdAsc().stream()
            .collect(Collectors.groupingBy(Persona::getEdificioId, LinkedHashMap::new, 
                Collectors.mapping(PersonaResponse::new, Collectors.toList())));
    }

    public List<PersonaResponse> porEdificio(String edificioId) {
        return repo.findByEdificioIdOrderByPersonaIdAsc(edificioId)
                .stream()
                .map(PersonaResponse::new)
                .toList();
    }

    @Transactional
    public PersonaResponse guardar(String edificioId, String rut, PersonaRequest dto){
        String rutNorm= rut.trim().toUpperCase();
        if (rutNorm.length() != 9)
            throw new ApiException(HttpStatus.BAD_REQUEST, "El RUT debe tener 9 caracteres");

        Persona p = repo.findByEdificioIdAndRut(edificioId, rutNorm)
                .orElseGet(() -> Persona.builder().edificioId(edificioId).rut(rutNorm).build());
        p.setNomPersona(dto.nomPersona().trim());
        p.setEstado(dto.estado());
        p.setHora(LocalTime.now(CHILE).format(HH_MM));
        p.setVisitante(dto.visitante());
        
        return new PersonaResponse(repo.save(p));
    }

    @Transactional
    public void eliminar(String edificioId, String rut) {
        if (repo.deleteByEdificioIdAndRut(edificioId, rut.trim().toUpperCase()) == 0)
            throw new ApiException(HttpStatus.NOT_FOUND, "Persona no encontrada");
    }

}