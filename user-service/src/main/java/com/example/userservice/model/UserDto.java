package com.example.userservice.model;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

/**
 * Simple DTO for user registration and profile.
 */
public class UserDto {
    private Long id;

    @NotBlank
    private String username;

    @NotBlank
    private String password;

    @Email
    private String email;

    // getters/setters
    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }
    public String getUsername(){ return username; }
    public void setUsername(String u){ this.username = u; }
    public String getPassword(){ return password; }
    public void setPassword(String p){ this.password = p; }
    public String getEmail(){ return email; }
    public void setEmail(String e){ this.email = e; }
}
