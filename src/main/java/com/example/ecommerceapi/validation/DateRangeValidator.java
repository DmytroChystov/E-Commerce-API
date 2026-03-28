package com.example.ecommerceapi.validation;

import com.example.ecommerceapi.entity.Order;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DateRangeValidator implements ConstraintValidator<ValidDateRange, Order> {

    @Override
    public boolean isValid(Order order, ConstraintValidatorContext context) {
        if (order.getStartDate() == null || order.getEndDate() == null) {
            return true;
        }

        return order.getStartDate().isBefore(order.getEndDate());
    }
}