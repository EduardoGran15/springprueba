package com.eduardo.backend.userapp.backend_userapp.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class User {
    
    
    @Column(unique=true)
    private long id;
    @Id
    @Column(unique=true)
    private String nombreUsuario;
    @Column(unique=true)
    private String contrasenaUsuario;
    private String Nombre;
    @Column(unique=true)
    private String Telefono;
    @Column(name = "telegram_id")
    private String telegramId;
    @Column(unique=true)
    private int numeroEmpleado;
    private String depto;
    public String getDepto() {
        return depto;
    }
    public void setDepto(String depto) {
        this.depto = depto;
    }
    public void setTelegramId(String telegramId) {
        this.telegramId = telegramId;
    }
    public String getTelegramId() { return telegramId; }
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String username) {
        this.Nombre = username;
    }

    public String getContrasenaUsuario() {
        return contrasenaUsuario;
    }

    public void setContrasenaUsuario(String password) {
        this.contrasenaUsuario = password;
    }

    public String getTelefono() {
        return Telefono;
    }

    public void setTelefono(String email) {
        this.Telefono = email;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }
    public int getNumeroEmpleado() {
        return numeroEmpleado;
    }
    public void setNumeroEmpleado(int numeroEmpleado) {
        this.numeroEmpleado = numeroEmpleado;
    }


}
