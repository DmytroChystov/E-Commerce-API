package com.example.ecommerceapi.dto.request;


import com.example.ecommerceapi.validation.PasswordMatch;
import com.example.ecommerceapi.validation.ValidPhone;
import com.example.ecommerceapi.validation.ValidURL;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO для регистрации пользователя
 *
 * @PasswordMatch - кастомная валидация на уровне класса
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@PasswordMatch  // ← Валидация совпадения паролей
public class RegisterRequest {

    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 30, message = "Username must be 3-30 characters")
    @Pattern(
            regexp = "^[a-zA-Z0-9_]+$",
            message = "Username can only contain letters, numbers and underscore"
    )
    private String username;

    @NotBlank(message = "Email is required")
    @Email(message = "Must be a valid email address")
    private String email;

    @ValidPhone  // ← Кастомная валидация телефона
    private String phone;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 100, message = "Password must be 8-100 characters")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).*$",
            message = "Password must contain at least one uppercase, one lowercase and one digit"
    )
    private String password;

    @NotBlank(message = "Confirm password is required")
    private String confirmPassword;

    @ValidURL
    private String website;
}