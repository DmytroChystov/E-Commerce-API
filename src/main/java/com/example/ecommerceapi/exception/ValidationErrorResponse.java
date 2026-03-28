package com.example.ecommerceapi.exception;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Ответ при ошибках валидации
 * Содержит Map с ошибками по полям
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ValidationErrorResponse {

    private int status;

    private String error;

    private String message;

    /**
     * Карта ошибок: поле → сообщение
     * Пример: {"username": "Username is required", "email": "Invalid email"}
     */
    private Map<String, String> errors;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;

    /**
     * Фабричный метод
     */
    public static ValidationErrorResponse of(Map<String, String> errors) {
        return ValidationErrorResponse.builder()
                .status(400)
                .error("Bad Request")
                .message("Validation failed")
                .errors(errors)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
