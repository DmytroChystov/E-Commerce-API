package com.example.ecommerceapi.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Валидатор для @ValidPhone
 */
public class PhoneNumberValidator implements ConstraintValidator<ValidPhone, String> {

    // Regex: опциональный +, затем 10-15 цифр
    private static final String PHONE_PATTERN = "^\\+?[0-9]{10,15}$";

    @Override
    public void initialize(ValidPhone annotation) {
        // Инициализация (если нужно)
    }

    @Override
    public boolean isValid(String phone, ConstraintValidatorContext context) {
        // null обрабатывается @NotNull/@NotBlank
        if (phone == null || phone.isBlank()) {
            return true;
        }

        // Проверка формата
        return phone.matches(PHONE_PATTERN);
    }
}
