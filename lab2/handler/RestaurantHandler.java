package com.example.lab2.handler;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import com.example.lab2.entity.MenuItem;

@Component
public class RestaurantHandler {

    public Mono<ServerResponse> getMenu(ServerRequest request) {
        Flux<MenuItem> menu = Flux.just(
                new MenuItem(1L, "Борщ український", 120.0, "Основна страва"),
                new MenuItem(2L, "Вареники з картоплею", 100.0, "Основна страва"),
                new MenuItem(3L, "Компот з вишні", 40.0, "Напій"),
                new MenuItem(4L, "Сирники з родзинками", 85.0, "Десерт")
        );

        return ServerResponse
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromProducer(menu, MenuItem.class));
    }
}

