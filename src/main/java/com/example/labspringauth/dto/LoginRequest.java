package com.example.labspringauth.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginRequest {

    @NotBlank(message = "Username є обов’язковим")
    private String username;

    @NotBlank(message = "Password є обов’язковим")
    private String password;

    // --- Гетери і сетери ---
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
