package ru.netology.bffservice.model;

import java.util.List;

public class UserProfileResponse {
    private UserDto user;
    private List<OrderDto> orders;

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }

    public List<OrderDto> getOrders() {
        return orders;
    }

    public void setOrders(List<OrderDto> orders) {
        this.orders = orders;
    }
}

