package com.example.Edificio.Config;

import com.example.Edificio.model.Edificio;
import com.example.Edificio.repository.EdificioRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@RequiredArgsConstructor
@Configuration
public class DataLoader implements CommandLineRunner {
    private final EdificioRepository ed;

    @Override
    public void run(String... args) throws Exception {
        if (ed.count() == 0) return; 
            ed.saveAll( List.of(
                    new Edificio("ED001", "Torre Central", 2),
                    new Edificio("ED002", "Edificio Los Condes", 1),
                    new Edificio("ED003", "Centro Empresarial Sur", 1),
                    new Edificio("ED004", "Torre Norte", 3)
            ));
        }
    }


