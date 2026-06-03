package com.eduardo.backend.userapp.backend_userapp.dto;

public class AuthResponse {
    private String authToken;
    private String userName;
    public AuthResponse(String authToken,String userName) {
        this.authToken = authToken;
        this.userName=userName;
    }

    public String getAuthToken() {
        return authToken;
    }

    public void setAuthToken(String authToken) {
        this.authToken = authToken;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
    
}
