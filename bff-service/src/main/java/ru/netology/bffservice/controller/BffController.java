package ru.netology.bffservice.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import ru.netology.bffservice.model.OrderDto;
import ru.netology.bffservice.model.UserDto;
import ru.netology.bffservice.model.UserProfileResponse;

import java.util.List;

@RestController
@RequestMapping("/api/site-bff")
public class BffController {

    private final WebClient webClient = WebClient.create();

    @GetMapping("api/site-bff/user/{userId}")
    public Mono<UserProfileResponse> getProfile(@PathVariable("userId") Long userId) {

        Mono<UserDto> userMono = webClient.get()
                .uri("http://localhost:8081/api/users/" + userId)
                .retrieve()
                .bodyToMono(UserDto.class);

        Mono<OrderDto[]> ordersMono = webClient.get()
                .uri("http://localhost:8082/api/orders/by-user/" + userId)
                .retrieve()
                .bodyToMono(OrderDto[].class);

        return Mono.zip(userMono, ordersMono)
                .map(tuple -> {
                    UserProfileResponse resp = new UserProfileResponse();
                    resp.setUser(tuple.getT1());
                    resp.setOrders(List.of(tuple.getT2()));
                    return resp;
                });
    }
}

