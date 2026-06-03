package com.eduardo.backend.userapp.backend_userapp.dto;

public class AdminLogResponse {
    private String linkingToken;
    private String adminDepto;
       public AdminLogResponse(String linkingToken,String deptoAdmin) {
        this.linkingToken = linkingToken;
        this.adminDepto=deptoAdmin;
    }
       public String getLinkingToken() {
           return linkingToken;
       }
       public void setLinkingToken(String linkingToken) {
           this.linkingToken = linkingToken;
       }
       public String getAdminDepto() {
           return adminDepto;
       }
       public void setAdminDepto(String adminDepto) {
           this.adminDepto = adminDepto;
       }


}
