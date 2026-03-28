package com.example.ecommerceapi.exception;
import org.springframework.http.HttpStatus;
/**
 * 409 - Дубликат ресурса
 */
public class DuplicateResourceException extends AppException {

    public DuplicateResourceException(String message) {
        super(message, HttpStatus.CONFLICT, "DUPLICATE_RESOURCE");
    }
}
