package ru.netology.orderservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.orderservice.model.Order;

@RestController
public class OrderController {

    @GetMapping("/api/orders/by-user/{userId}")
    public Order getOrderById(@PathVariable Long orderId) {
        return new Order(orderId, 1L, "Продукт", 2);
    }
}

