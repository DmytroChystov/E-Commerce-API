package com.example.ecommerceapi.exception;

import org.springframework.http.HttpStatus;

public class InsufficientStockException extends RuntimeException {

    public InsufficientStockException(String product, int available, int requested) {
        super("Not enough stock for product: " + product +
                ". Available: " + available +
                ", requested: " + requested);
    }

    public HttpStatus getStatus() {
        return HttpStatus.BAD_REQUEST;
    }

    public String getErrorCode() {
        return "INSUFFICIENT_STOCK";
    }
}