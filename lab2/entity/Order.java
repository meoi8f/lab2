package com.example.lab2.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    private Long id;
    private Client client;
    private List<OrderItem> items;
    private LocalDateTime orderTime;
    private String status; // "Нове", "Підтверджене", "Готується", "Готове", "Оплачене"
}

