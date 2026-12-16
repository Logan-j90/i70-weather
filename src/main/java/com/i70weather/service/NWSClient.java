package com.i70weather.service;

import java.net.URI;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.fasterxml.jackson.databind.JsonNode;

@Component
public class NWSClient {
    private final RestClient client;

    public NWSClient(RestClient.Builder builder) {
        this.client = builder
            .baseUrl("https://api.weather.gov")
            .defaultHeader("User-Agent",
    "I70Weather/1.0 (https://github.com/Logan-j90/i70-weather)")
                .build();
    }

public JsonNode getPoint(double latitude, double longitude) {

    return client.get()
        .uri("/points/{latitude},{longitude}",
            latitude, longitude)
            .retrieve()
            .body(JsonNode.class);
}

public JsonNode getHourlyForecast(String forecastUrl) {

    return client.get()
        .uri(URI.create(forecastUrl))
        .retrieve()
        .body(JsonNode.class);
}

}

