package com.eduardo.backend.userapp.backend_userapp.models.entities;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="fechaReposicion")
public class FechaReposicion {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long idFechaIncidencia;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd MM yyyy")
    private LocalDate fechaPagoReposicion;
    private int horasReposicion;
    private long idReposicion;
    public long getIdFechaIncidencia() {
        return idFechaIncidencia;
    }
    public void setIdFechaIncidencia(long idFechaIncidencia) {
        this.idFechaIncidencia = idFechaIncidencia;
    }
    public LocalDate getFechaPagoReposicion() {
        return fechaPagoReposicion;
    }
    public void setFechaPagoReposicion(LocalDate fechaPagoReposicion) {
        this.fechaPagoReposicion = fechaPagoReposicion;
    }
    public int getHorasReposicion() {
        return horasReposicion;
    }
    public void setHorasReposicion(int horasReposicion) {
        this.horasReposicion = horasReposicion;
    }
    public long getIdReposicion() {
        return idReposicion;
    }
    public void setIdReposicion(long  idReposicion) {
        this.idReposicion = idReposicion;
    }
    
    
}
