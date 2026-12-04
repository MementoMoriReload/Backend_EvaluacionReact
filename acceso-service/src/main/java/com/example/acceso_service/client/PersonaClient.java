package com.example.acceso_service.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

import com.example.acceso_service.DTO.PersonaRequest;
import com.example.acceso_service.DTO.PersonaResponse;
import com.example.acceso_service.Exception.ApiException;

@Component
public class PersonaClient {
    private final RestClient http;

    public PersonaClient(RestClient.Builder b, @Value("${services.persona.url}") String url) {
        this.http = b.baseUrl(url).build();
    }

    public PersonaResponse guardar(String edificioId, String rut, PersonaRequest body) {
        try {
            return http.put().uri("/api/v1/personas/{e}/{r}", edificioId, rut)
                    .body(body).retrieve().body(PersonaResponse.class);
        } catch (HttpClientErrorException e) {
            throw new ApiException(HttpStatus.valueOf(e.getStatusCode().value()), "No se pudo registrar la persona");
        } catch (ResourceAccessException e) {
            throw new ApiException(HttpStatus.SERVICE_UNAVAILABLE, "El servicio de personas no está disponible");
        }
    }

}
