package com.example.ecommerceapi.dto.request;


import com.example.ecommerceapi.validation.CreateValidation;
import com.example.ecommerceapi.validation.UpdateValidation;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {

    /**
     * ID:
     * - При CREATE: должен быть null
     * - При UPDATE: обязателен
     */
    @Null(
            groups = CreateValidation.class,
            message = "ID must be null when creating product"
    )
    @NotNull(
            groups = UpdateValidation.class,
            message = "ID is required when updating product"
    )
    private Long id;

    /**
     * Name: обязателен для обеих операций
     */
    @NotBlank(
            groups = {CreateValidation.class, UpdateValidation.class},
            message = "Product name is required"
    )
    @Size(
            groups = {CreateValidation.class, UpdateValidation.class},
            min = 3, max = 200,
            message = "Name must be 3-200 characters"
    )
    private String name;

    @Size(
            groups = {CreateValidation.class, UpdateValidation.class},
            max = 1000,
            message = "Description max 1000 characters"
    )
    private String description;

    /**
     * Price: обязателен только при CREATE
     */
    @NotNull(
            groups = CreateValidation.class,
            message = "Price is required"
    )
    @DecimalMin(
            groups = {CreateValidation.class, UpdateValidation.class},
            value = "0.01",
            message = "Price must be at least 0.01"
    )
    @DecimalMax(
            groups = {CreateValidation.class, UpdateValidation.class},
            value = "1000000.00",
            message = "Price must not exceed 1,000,000"
    )
    private BigDecimal price;

    /**
     * Stock: обязателен только при CREATE
     */
    @NotNull(
            groups = CreateValidation.class,
            message = "Stock is required"
    )
    @Min(
            groups = {CreateValidation.class, UpdateValidation.class},
            value = 0,
            message = "Stock cannot be negative"
    )
    private Integer stock;
}
