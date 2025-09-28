package com.example.datos_terremotos.service;

import com.example.datos_terremotos.model.TerremotoEvento;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class TerremotoServicio {

    private final KafkaTemplate<String, TerremotoEvento> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private static final String TOPIC = "datos_terremotos";
    private static final String API_URL = "https://earthquake.usgs.gov/earthquakes/feed/v1.0/summary/all_hour.geojson";

    @Scheduled(fixedRate = 60000)
    public void obtenerYPublicarTerremotos() {
        RestTemplate restTemplate = new RestTemplate();
        String json = restTemplate.getForObject(API_URL, String.class);

        try {
            JsonNode root = objectMapper.readTree(json);
            JsonNode features = root.get("features");

            for (JsonNode feature : features) {
                JsonNode properties = feature.get("properties");

                TerremotoEvento evento = new TerremotoEvento();
                evento.setId(feature.get("id").asText());
                evento.setLugar(properties.get("place").asText());
                evento.setMagnitud(properties.get("mag").asDouble());
                evento.setTiempo(properties.get("time").asLong());

                kafkaTemplate.send(TOPIC, evento);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}