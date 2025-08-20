package ru.netology.userservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.userservice.model.User;

@RestController
public class UserController {

    @GetMapping("/api/users/{userId}")
    public User getUserById(@PathVariable Long userId) {
        // Здесь можно добавить логику для получения пользователя из БД
        return new User(userId, "Иван Иванов", "Москва, ул. Ленина, 1", "1234567890", "ivan@example.com");
    }
}

