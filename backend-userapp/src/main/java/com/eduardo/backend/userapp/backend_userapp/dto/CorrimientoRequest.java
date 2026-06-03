package com.eduardo.backend.userapp.backend_userapp.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

public class CorrimientoRequest {
    private String token;  
    private String username;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd MM yyyy")
    private LocalDate fechaIncidencia;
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
    

}
