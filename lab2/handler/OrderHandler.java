package com.example.lab2.handler;

import com.example.lab2.entity.*;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class OrderHandler {

    // POST /order — створення замовлення
    public Mono<ServerResponse> createOrder(ServerRequest request) {
        // отримуємо замовлення з тіла запиту (JSON -> Order)
        Mono<Order> orderMono = request.bodyToMono(Order.class);

        return orderMono.flatMap(order -> {
            order.setId(1L);
            order.setOrderTime(LocalDateTime.now());
            order.setStatus("Нове");

            return ServerResponse
                    .ok()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(BodyInserters.fromValue(order));
        });
    }

    // GET /order/example — приклад замовлення (демо)
    public Mono<ServerResponse> getExampleOrder(ServerRequest request) {
        Client client = new Client(1L, "Іван", "Петренко", "380501112233");
        MenuItem item1 = new MenuItem(1L, "Борщ", 120.0, "Основна страва");
        MenuItem item2 = new MenuItem(2L, "Компот", 40.0, "Напій");

        OrderItem oi1 = new OrderItem(1L, item1, 1);
        OrderItem oi2 = new OrderItem(2L, item2, 2);

        Order order = new Order(
                1L,
                client,
                List.of(oi1, oi2),
                LocalDateTime.now(),
                "Нове"
        );

        return ServerResponse
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(order));
    }
}

