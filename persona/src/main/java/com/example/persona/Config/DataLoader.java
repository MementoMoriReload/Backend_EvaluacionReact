package com.example.persona.Config;

import com.example.persona.model.Estado;
import com.example.persona.model.Persona;
import com.example.persona.repository.PersonaRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@RequiredArgsConstructor
@Configuration
public class DataLoader implements CommandLineRunner {
    private final PersonaRepository pr;

     @Override
    public void run(String... args) {
        if (pr.count() > 0) return;

        pr.saveAll(List.of(
                p("ED001", "Juan Pérez",       "223162485", Estado.DENTRO, "08:30"),
                p("ED001", "María Gómez",      "719676766", Estado.FUERA,  "12:15"),
                p("ED001", "Carlos Silva",     "267824045", Estado.DENTRO, "09:05"),
                p("ED002", "Ana Torres",       "17252043K", Estado.DENTRO, "10:00"),
                p("ED002", "Pedro Morales",    "176520288", Estado.FUERA,  "11:40"),
                p("ED003", "Fernandito Silva", "213020218", Estado.DENTRO, "10:00"),
                p("ED003", "Anthony Miles",    "212030201", Estado.FUERA,  "11:40"),
                p("ED004", "Hernan Hernan",    "281654926", Estado.DENTRO, "13:00"),
                p("ED004", "Pancho Floo",      "216202023", Estado.FUERA,  "13:50")));
    }
private Persona p(String edificioId, String nombre, String rut, Estado estado, String hora) {
        return Persona.builder()
                .edificioId(edificioId)
                .nomPersona(nombre)
                .rut(rut)
                .estado(estado)
                .hora(hora)
                .visitante(false)
                .build();
    }
    }


