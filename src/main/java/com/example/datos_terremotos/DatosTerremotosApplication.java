package com.example.datos_terremotos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DatosTerremotosApplication {
    public static void main(String[] args) {
        SpringApplication.run(DatosTerremotosApplication.class, args);
    }
}