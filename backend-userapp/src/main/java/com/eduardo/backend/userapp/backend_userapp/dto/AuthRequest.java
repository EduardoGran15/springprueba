package com.eduardo.backend.userapp.backend_userapp.dto;

public class AuthRequest {
    private String jwtToken;
    private String telegramaId;
    private String numeroTelefono;
    public String getJwtToken() {
        return jwtToken;
    }
    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }
    public String getTelegramaId() {
        return telegramaId;
    }
    public void setTelegramaId(String telegramaid) {
        this.telegramaId = telegramaid;
    }
    public String getNumeroTelefono() {
        return numeroTelefono;
    }
    public void setNumeroTelefono(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
    }
    
}
