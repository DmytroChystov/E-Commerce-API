package com.example.ecommerceapi.controller;

import com.example.ecommerceapi.dto.request.LoginRequest;
import com.example.ecommerceapi.dto.request.RegisterRequest;
import com.example.ecommerceapi.dto.response.UserResponse;
import com.example.ecommerceapi.entity.User;
import com.example.ecommerceapi.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Контроллер аутентификации
 *
 * @Valid - активирует валидацию для DTO
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    /**
     * Регистрация
     *
     * @Valid активирует валидацию RegisterRequest:
     * - Проверка аннотаций (@NotBlank, @Email, @Size, etc)
     * - Проверка @PasswordMatch на уровне класса
     * - Если валидация не прошла → MethodArgumentNotValidException
     * - GlobalExceptionHandler ловит и возвращает ValidationErrorResponse
     */
    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
        User user = userService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(UserResponse.from(user));
    }

    /**
     * Вход
     */
    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginRequest request) {
        // Упрощённая версия (в реальном проекте - JWT)
        return ResponseEntity.ok("Login successful");
    }
}
