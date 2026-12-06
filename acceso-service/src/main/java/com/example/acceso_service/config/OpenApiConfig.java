package com.example.acceso_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI api() {
        return new OpenAPI().info(new Info()
                .title("Acceso Seguro - Acceso")
                .description("Registro de entradas y salidas de personas")
                .version("1.0"));
    }
}