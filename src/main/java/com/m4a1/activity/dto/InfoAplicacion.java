package com.m4a1.activity.dto;

import java.time.LocalDateTime;
import java.util.List;

public class InfoAplicacion {

    private String estado;
    private LocalDateTime fechaHora;
    private String descripcion;
    private List<String> endpoints;
    private String path;
    private String comandoEjecucion;

    public InfoAplicacion(String estado,
                          LocalDateTime fechaHora,
                          String descripcion,
                          List<String> endpoints,
                          String path,
                          String comandoEjecucion) {
        this.estado = estado;
        this.fechaHora = fechaHora;
        this.descripcion = descripcion;
        this.endpoints = endpoints;
        this.path = path;
        this.comandoEjecucion = comandoEjecucion;
    }

    public String getEstado() {
        return estado;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public List<String> getEndpoints() {
        return endpoints;
    }

    public String getPath() {
        return path;
    }
    
    public String getComandoEjecucion() {
        return comandoEjecucion;
    }

    

}
