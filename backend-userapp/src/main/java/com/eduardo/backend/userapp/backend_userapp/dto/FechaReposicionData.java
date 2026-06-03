package com.eduardo.backend.userapp.backend_userapp.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

public class FechaReposicionData {

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd MM yyyy")
    private LocalDate fecha;
    
    private String valor;
    public LocalDate getFecha() {
        return fecha;
    }
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    public String getValor() {
        return valor;
    }
    public void setValor(String valor) {
        this.valor = valor;
    }

    
    
}
