package com.eduardo.backend.userapp.backend_userapp.models.entities;


import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="incidencias")
public class Incidencias {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long idIncidencia;
    private int horasAdeudo;
    private String tipo;
    private long NumeroTarjeta;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    private LocalDate fechaIncidencia;
   
  

    public long getIdIncidencia() {
        return idIncidencia;
    }

    public void setIdIncidencia(long idIncidencia) {
        this.idIncidencia = idIncidencia;
    }

    public int getHorasAdeudo() {
        return horasAdeudo;
    }

    public void setHorasAdeudo(int horasAdeudo) {
        this.horasAdeudo = horasAdeudo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public long getNumeroTarjeta() {
        return NumeroTarjeta;
    }

    public void setNumeroTarjeta(long NumeroTarjeta) {
        this.NumeroTarjeta = NumeroTarjeta;
    }

    public LocalDate getFechaIncidencia() {
        return fechaIncidencia;
    }

    public void setFechaIncidencia(LocalDate fechaIncidencia) {
        this.fechaIncidencia = fechaIncidencia;
    }

    
}
