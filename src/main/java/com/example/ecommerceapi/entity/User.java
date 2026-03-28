package com.example.ecommerceapi.entity;


import com.example.ecommerceapi.validation.ValidURL;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Username валидация:
     * - Не пустой
     * - 3-30 символов
     * - Только буквы, цифры, подчёркивание
     */
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 30, message = "Username must be 3-30 characters")
    @Pattern(
            regexp = "^[a-zA-Z0-9_]+$",
            message = "Username can only contain letters, numbers and underscore"
    )
    @Column(unique = true, nullable = false)
    private String username;

    /**
     * Email валидация:
     * - Не пустой
     * - Формат email
     */
    @NotBlank(message = "Email is required")
    @Email(message = "Must be a valid email address")
    @Column(unique = true, nullable = false)
    private String email;

    /**
     * Пароль НЕ валидируется в Entity
     * (валидируется в DTO перед сохранением)
     */
    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private Boolean enabled = true;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @ValidURL
    private String website;
}