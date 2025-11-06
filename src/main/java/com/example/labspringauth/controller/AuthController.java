package com.example.labspringauth.controller;

import com.example.labspringauth.dto.LoginRequest;
import com.example.labspringauth.dto.RegisterRequest;
import com.example.labspringauth.exception.ValidationException;
import com.example.labspringauth.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    // 🔹 Впроваджуємо сервіс через конструктор
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // --- Реєстрація ---
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        try {
            String result = authService.register(request);
            return ResponseEntity.ok(result);
        } catch (ValidationException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("❌ Помилка: " + e.getMessage());
        }
    }

    // --- Авторизація ---
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        try {
            String result = authService.login(request);
            return ResponseEntity.ok(result);
        } catch (ValidationException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("❌ Помилка: " + e.getMessage());
        }
    }
}
