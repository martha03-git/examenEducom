package com.example.datos_terremotos.kafka;

import com.example.datos_terremotos.model.TerremotoEvento;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumidorKafka {

    @KafkaListener(topics = "datos_terremotos", groupId = "grupo-terremotos")
    public void consumir(TerremotoEvento evento) {
        System.out.println("📥 Evento recibido desde Kafka:");
        System.out.println("🔹 ID: " + evento.getId());
        System.out.println("🔹 Lugar: " + evento.getLugar());
        System.out.println("🔹 Magnitud: " + evento.getMagnitud());
        System.out.println("🔹 Tiempo: " + evento.getTiempo());
        System.out.println("-------------------------------");
    }
}