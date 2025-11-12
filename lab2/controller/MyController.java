package com.example.lab2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import com.example.lab2.entity.MenuItem;

@RestController
public class MyController {

    @GetMapping("/menuItems")
    public Flux<MenuItem> getMenuItems() {
        return Flux.just(
                new MenuItem(1L, "Борщ український", 120.0, "Основна страва"),
                new MenuItem(2L, "Вареники з картоплею", 100.0, "Основна страва"),
                new MenuItem(3L, "Компот з вишні", 40.0, "Напій"),
                new MenuItem(4L, "Десерт — Сирник з родзинками", 85.0, "Десерт")
        );
    }
}
