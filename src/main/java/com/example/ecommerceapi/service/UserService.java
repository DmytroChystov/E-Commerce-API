package com.example.ecommerceapi.service;

import com.example.ecommerceapi.dto.request.RegisterRequest;
import com.example.ecommerceapi.entity.User;
import com.example.ecommerceapi.exception.DuplicateResourceException;
import com.example.ecommerceapi.exception.ResourceNotFoundException;
import com.example.ecommerceapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;

    /**
     * Регистрация пользователя
     *
     * Валидация:
     * 1. @Valid в контроллере проверяет формат полей
     * 2. Здесь проверяем бизнес-правила (уникальность)
     */
    @Transactional
    public User register(RegisterRequest request) {
        // Проверка уникальности username
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateResourceException(
                    "Username already taken: " + request.getUsername()
            );
        }

        // Проверка уникальности email
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException(
                    "Email already registered: " + request.getEmail()
            );
        }

        // Создание пользователя
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword()); // В реальном проекте - encode!
        user.setEnabled(true);

        return userRepository.save(user);
    }

    /**
     * Найти пользователя по username
     */
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User", "username", username
                ));
    }
}