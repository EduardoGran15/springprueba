package com.eduardo.backend.userapp.backend_userapp.dto;

public class AdminLogRequest {
    private String username;
    private String password;
    public AdminLogRequest (){}
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    
}
