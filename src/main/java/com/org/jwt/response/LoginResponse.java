package com.org.jwt.response;

public class LoginResponse {

    String token;
    Long expirationTime;

    public LoginResponse() {
    }

    public LoginResponse(String token, Long expirationTime) {
        this.token = token;
        this.expirationTime = expirationTime;
    }



    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Long getExpirationTime() {
        return expirationTime;
    }

    public void setExpirationTime(Long expirationTime) {
        this.expirationTime = expirationTime;
    }
}
