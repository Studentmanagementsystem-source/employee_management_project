package com.example.userservice.model;

/**
 * Login response payload containing JWT token.
 */
public class AuthResponse {
    private String token;
    public AuthResponse(String token){ this.token = token;}
    public String getToken(){ return token;}
    public void setToken(String t){ this.token = t;}
}
