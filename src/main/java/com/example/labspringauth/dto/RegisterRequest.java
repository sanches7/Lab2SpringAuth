package com.example.labspringauth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import java.time.LocalDate;

public class RegisterRequest {

    @NotBlank(message = "Username є обов’язковим")
    private String username;

    @NotBlank(message = "Password є обов’язковим")
    private String password;

    @Email(message = "Невірний формат email")
    @NotBlank(message = "Email є обов’язковим")
    private String email;

    @Past(message = "Дата народження має бути в минулому")
    private LocalDate birthday;

    private String phoneNumber; // необов’язкове поле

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
