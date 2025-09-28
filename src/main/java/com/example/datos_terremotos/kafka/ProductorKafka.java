package com.example.datos_terremotos.kafka;

import com.example.datos_terremotos.model.TerremotoEvento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProductorKafka {

    private final KafkaTemplate<String, TerremotoEvento> kafkaTemplate;

    @Autowired
    public ProductorKafka(KafkaTemplate<String, TerremotoEvento> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void enviarMensaje(String topic, TerremotoEvento evento) {
        kafkaTemplate.send(topic, evento);
    }
}