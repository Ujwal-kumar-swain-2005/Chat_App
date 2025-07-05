package com.example.ChatAppWebSock.response;


public class AuthResponse {
    private String jwt;
    private boolean isAuthorised;

    public AuthResponse() {
    }

    public AuthResponse(String jwt, boolean isAuthorised) {
        this.jwt = jwt;
        this.isAuthorised = isAuthorised;
    }

    public String getJwt() {
        return jwt;
    }

    public void setJwt(String jwt) {
        this.jwt = jwt;
    }

    public boolean isAuthorised() {
        return isAuthorised;
    }

    public void setAuthorised(boolean authorised) {
        isAuthorised = authorised;
    }
}
