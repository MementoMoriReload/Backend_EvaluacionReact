package com.example.persona.Config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI api() {
        return new OpenAPI().info(new Info()
                .title("Acceso Seguro - Persona")
                .description("Catálogo de personas por edificio")
                .version("1.0"));
    }
}
