package com.example.ecommerceapi.controller;

import com.example.ecommerceapi.dto.request.ProductRequest;
import com.example.ecommerceapi.entity.Product;
import com.example.ecommerceapi.service.ProductService;
import com.example.ecommerceapi.validation.CreateValidation;
import com.example.ecommerceapi.validation.UpdateValidation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.findAll();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = productService.findById(id);
        return ResponseEntity.ok(product);
    }

    /**
     * Создание товара
     *
     * @Validated(CreateValidation.class) - валидация для CREATE:
     * - ID должен быть null
     * - Все обязательные поля должны быть заполнены
     */
    @PostMapping
    public ResponseEntity<Product> createProduct(
            @Validated(CreateValidation.class) @RequestBody ProductRequest request) {

        Product product = productService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    /**
     * Обновление товара
     *
     * @Validated(UpdateValidation.class) - валидация для UPDATE:
     * - ID обязателен
     * - Можно обновить только некоторые поля
     */
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long id,
            @Validated(UpdateValidation.class) @RequestBody ProductRequest request) {

        Product product = productService.update(id, request);
        return ResponseEntity.ok(product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
