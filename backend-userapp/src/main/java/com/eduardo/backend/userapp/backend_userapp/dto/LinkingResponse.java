package com.eduardo.backend.userapp.backend_userapp.dto;

public class LinkingResponse {
    private String linkingToken;
    private String userPhone;

    public LinkingResponse(String linkingToken,String userName) {
        this.linkingToken = linkingToken;
        this.userPhone=userName;
    }

    // El Getter es fundamental para que Spring pueda generar el JSON
    public String getLinkingToken() {
        return linkingToken;
    }

    public void setLinkingToken(String linkingToken) {
        this.linkingToken = linkingToken;
    }

    public String getUserPhone() {
        return userPhone;
    }

    public void setUserPhone(String userName) {
        this.userPhone = userName;
    }
    
}
