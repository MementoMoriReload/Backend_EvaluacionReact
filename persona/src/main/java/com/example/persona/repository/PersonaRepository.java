package com.example.persona.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.persona.model.Persona;

@Repository 
public interface PersonaRepository extends JpaRepository<Persona, Long> {
    List<Persona> findAllByOrderByEdificioIdAscPersonaIdAsc();
    List<Persona> findByEdificioIdOrderByPersonaIdAsc(String edificioId);
    Optional<Persona> findByEdificioIdAndRut(String edificioId, String rut);
    long deleteByEdificioIdAndRut(String edificioId, String rut);
}
