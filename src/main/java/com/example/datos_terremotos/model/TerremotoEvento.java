package com.example.datos_terremotos.model;

import lombok.Data;

@Data
public class TerremotoEvento {


    private String id;
    private String lugar;
    private double magnitud;
    private long tiempo;
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }
    public double getMagnitud() {
        return magnitud;
    }

    public void setMagnitud(double magnitud) {
        this.magnitud = magnitud;
    }




    public long getTiempo() {
        return tiempo;
    }

    public void setTiempo(long tiempo) {
        this.tiempo = tiempo;
    }


}