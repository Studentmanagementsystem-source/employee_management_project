package com.example.userservice.model;

import javax.validation.constraints.NotBlank;

/**
 * Login request payload.
 */
public class AuthRequest {
    @NotBlank
    private String username;
    @NotBlank
    private String password;
    // getters/setters
    public String getUsername(){ return username;}
    public void setUsername(String u){ this.username = u;}
    public String getPassword(){ return password;}
    public void setPassword(String p){ this.password = p;}
}
