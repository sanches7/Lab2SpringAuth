package com.example.labspringauth.service;

import com.example.labspringauth.dto.LoginRequest;
import com.example.labspringauth.dto.RegisterRequest;
import com.example.labspringauth.exception.ValidationException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class AuthService {

    // 🔹 Метод для реєстрації
    public String register(RegisterRequest request) {
        System.out.println("▶ Отримано запит на реєстрацію користувача: " + request.getUsername());

        validateRegisterData(request);

        System.out.println("✅ Реєстрація успішна для користувача: " + request.getUsername());
        return "Mock: користувач успішно зареєстрований!";
    }

    // 🔹 Метод для авторизації
    public String login(LoginRequest request) {
        System.out.println("▶ Отримано запит на авторизацію користувача: " + request.getUsername());

        validateLoginData(request);

        System.out.println("✅ Авторизація успішна для користувача: " + request.getUsername());
        return "Mock: користувач успішно авторизований!";
    }

    // --- Перевірка даних реєстрації ---
    private void validateRegisterData(RegisterRequest request) {
        if (isBlank(request.getUsername()))
            throw new ValidationException("Username є обов’язковим");

        if (isBlank(request.getPassword()))
            throw new ValidationException("Password є обов’язковим");

        if (isBlank(request.getEmail()) || !request.getEmail().contains("@"))
            throw new ValidationException("Email має бути у правильному форматі");

        if (request.getBirthday() == null || request.getBirthday().isAfter(LocalDate.now()))
            throw new ValidationException("Birthday має бути в минулому");
    }

    // --- Перевірка даних логіну ---
    private void validateLoginData(LoginRequest request) {
        if (isBlank(request.getUsername()))
            throw new ValidationException("Username є обов’язковим");

        if (isBlank(request.getPassword()))
            throw new ValidationException("Password є обов’язковим");
    }

    // --- Допоміжний метод ---
    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
