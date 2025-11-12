package com.example.lab2.router;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;
import com.example.lab2.handler.RestaurantHandler;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.accept;

@Configuration
public class RestaurantRouter {

    @Bean
    public RouterFunction<ServerResponse> restaurantRoutes(RestaurantHandler handler) {
        return RouterFunctions
                .route(GET("/menu").and(accept(MediaType.APPLICATION_JSON)), handler::getMenu);
    }
}
