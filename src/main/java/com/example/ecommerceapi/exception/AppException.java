package com.example.ecommerceapi.exception;


import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * Базовое исключение приложения
 * Все кастомные исключения наследуются от него
 */
@Getter
public class AppException extends RuntimeException {

    private final HttpStatus status;
    private final String errorCode;

    public AppException(String message, HttpStatus status, String errorCode) {
        super(message);
        this.status = status;
        this.errorCode = errorCode;
    }
}
