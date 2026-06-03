package com.eduardo.backend.userapp.backend_userapp.dto;
import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

public class ReposicionRequest {
    private String token;  
    private String username;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd MM yyyy")
    private LocalDate fechaIncidencia;
    private List<FechaReposicionData> fechasReposicion;
    private int horasFalta;
    public int getHorasFalta() {
        return horasFalta;
    }
    public void setHorasFalta(int horasFalta) {
        this.horasFalta = horasFalta;
    }
    public String getToken() {
        return token;
    }
    public void setToken(String token) {
        this.token = token;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public LocalDate getFechaIncidencia() {
        return fechaIncidencia;
    }
    public void setFechaIncidencia(LocalDate fechaIncidencia) {
        this.fechaIncidencia = fechaIncidencia;
    }
    public List<FechaReposicionData> getFechasReposicion() {
        return fechasReposicion;
    }
    public void setFechasReposicion(List<FechaReposicionData> fechasReposicion) {
        this.fechasReposicion = fechasReposicion;
    }

    
}
