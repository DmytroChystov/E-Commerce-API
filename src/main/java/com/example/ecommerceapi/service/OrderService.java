package com.example.ecommerceapi.service;

import com.example.ecommerceapi.dto.request.OrderRequest;
import com.example.ecommerceapi.entity.Order;
import com.example.ecommerceapi.entity.OrderStatus;
import com.example.ecommerceapi.entity.Product;
import com.example.ecommerceapi.entity.User;
import com.example.ecommerceapi.exception.InsufficientStockException;
import com.example.ecommerceapi.exception.ResourceNotFoundException;
import com.example.ecommerceapi.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductService productService;
    private final UserService userService;

    /**
     * Создание заказа
     *
     * Бизнес-валидация:
     * 1. Товар существует
     * 2. Достаточно товара на складе
     * 3. Вычисление totalPrice
     * 4. Уменьшение stock
     */
    @Transactional
    public Order create(OrderRequest request, String username) {
        // 1. Найти пользователя
        User user = userService.findByUsername(username);

        // 2. Найти товар
        Product product = productService.findById(request.getProductId());

        // 3. Проверка наличия на складе
        if (product.getStock() < request.getQuantity()) {
            throw new InsufficientStockException(
                    product.getName(),
                    product.getStock(),
                    request.getQuantity()
            );
        }

        // 4. Вычислить итоговую цену
        BigDecimal totalPrice = product.getPrice()
                .multiply(BigDecimal.valueOf(request.getQuantity()));

        // 5. Создать заказ
        Order order = new Order();
        order.setUser(user);
        order.setProduct(product);
        order.setQuantity(request.getQuantity());
        order.setTotalPrice(totalPrice);
        order.setStatus(OrderStatus.PENDING);

        // 6. Уменьшить stock
        product.setStock(product.getStock() - request.getQuantity());

        return orderRepository.save(order);
    }

    public Order findById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order", id));
    }
}
