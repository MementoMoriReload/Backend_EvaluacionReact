package com.example.acceso_service.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

import com.example.acceso_service.Exception.ApiException;

@Component
public class EdificioClient {
    private final RestClient http;

    public EdificioClient(RestClient.Builder b, @Value("${services.edificio.url}") String url) {
        this.http = b.baseUrl(url).build();
    }

    public void existe(String id) {
        try {
            http.get().uri("/api/v1/edificio/{id}", id).retrieve().toBodilessEntity();
        } catch (HttpClientErrorException.NotFound e) {
            throw new ApiException(HttpStatus.NOT_FOUND, "El edificio no existe");
        } catch (ResourceAccessException e) {
            throw new ApiException(HttpStatus.SERVICE_UNAVAILABLE, "El servicio de edificios no está disponible");
        }
    }

}
