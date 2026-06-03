package com.eduardo.backend.userapp.backend_userapp.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
public class DataCorrimiento {
    private int noTarjeta;
    private String nombreDocente;
    private String tipoIncidencia;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd MM yyyy")
    private LocalDate fechaIncidencia;
    public int getNoTarjeta() {
        return noTarjeta;
    }
    public void setNoTarjeta(int noTarjeta) {
        this.noTarjeta = noTarjeta;
    }
    public String getNombreDocente() {
        return nombreDocente;
    }
    public void setNombreDocente(String nombreDocente) {
        this.nombreDocente = nombreDocente;
    }
    public String getTipoIncidencia() {
        return tipoIncidencia;
    }
    public void setTipoIncidencia(String tipoIncidencia) {
        this.tipoIncidencia = tipoIncidencia;
    }
    public LocalDate getFechaIncidencia() {
        return fechaIncidencia;
    }
    public void setFechaIncidencia(LocalDate fechaIncidencia) {
        this.fechaIncidencia = fechaIncidencia;
    }
   
    
}
