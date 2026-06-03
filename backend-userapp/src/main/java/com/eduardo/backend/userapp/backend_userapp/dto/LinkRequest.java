package com.eduardo.backend.userapp.backend_userapp.dto;


public class LinkRequest {
    private String token;      // El UUID que estaba en el código QR
    private String telegramId; // El ID que obtuvimos de ctx.from.id en el bot
    private String usrphone;

    // Constructor vacío (necesario para que Spring pueda crearlo)
    public LinkRequest() {}

    // Getters y Setters (obligatorios para que Spring llene los datos)
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getTelegramId() { return telegramId; }
    public void setTelegramId(String telegramId) { this.telegramId = telegramId; }

    public String getUsrphone() {return usrphone;}

    public void setUsrphone(String userPhone) {this.usrphone = userPhone;}
}
