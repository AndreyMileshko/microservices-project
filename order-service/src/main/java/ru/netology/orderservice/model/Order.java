package ru.netology.orderservice.model;

public class Order {
    private Long id;
    private Long userId;
    private String product;
    private int quantity;

    public Order(Long id, Long userId, String product, int quantity) {
        this.id = id;
        this.userId = userId;
        this.product = product;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public String getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
}
