package com.example.ecommerceapi.controller;

import com.example.ecommerceapi.dto.request.OrderRequest;
import com.example.ecommerceapi.entity.Order;
import com.example.ecommerceapi.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    /**
     * Создание заказа
     *
     * Валидация:
     * 1. @Valid проверяет OrderRequest
     * 2. OrderService.create() проверяет бизнес-правила (stock)
     */
    @PostMapping
    public ResponseEntity<Order> createOrder(
            @Valid @RequestBody OrderRequest request,
            @RequestHeader("X-Username") String username) {  // Упрощённо

        Order order = orderService.create(request, username);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        Order order = orderService.findById(id);
        return ResponseEntity.ok(order);
    }
}
