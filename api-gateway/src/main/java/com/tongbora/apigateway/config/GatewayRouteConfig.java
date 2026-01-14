package com.tongbora.apigateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRouteConfig {

    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder) {
        return builder.routes()

                // Product Service
                .route("product-service", r -> r
                        .path("/api/v1/products/**")
//                        .uri("http://localhost:8081")
                        .uri("lb://PRODUCT-SERVICE")

                )

                // User Service
                .route("user-service", r -> r
                        .path("/api/users/**")
                        .uri("http://localhost:8082")
                )

                .build();
    }
}



