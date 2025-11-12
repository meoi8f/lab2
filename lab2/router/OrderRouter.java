package com.example.lab2.router;

import com.example.lab2.handler.OrderHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;

@Configuration
public class OrderRouter {

    @Bean
    public RouterFunction<ServerResponse> orderRoutes(OrderHandler handler) {
        return RouterFunctions
                .route(GET("/order/example").and(accept(MediaType.APPLICATION_JSON)), handler::getExampleOrder)
                .andRoute(POST("/order").and(accept(MediaType.APPLICATION_JSON)), handler::createOrder);
    }
}
