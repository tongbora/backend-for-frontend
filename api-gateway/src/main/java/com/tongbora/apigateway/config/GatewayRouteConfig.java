package com.tongbora.apigateway.config;

import com.google.common.net.HttpHeaders;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

@Configuration
public class GatewayRouteConfig {

    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // Next.js Frontend Routes
                .route("nextjs-home", r -> r
                        .path("/")
                        .filters(f -> f.preserveHostHeader())
                        .uri("http://localhost:3000"))

                .route("nextjs-static", r -> r
                        .path("/favicon.ico", "/public/**", "/_next/**", "/static/**")
                        .filters(f -> f.preserveHostHeader())
                        .uri("http://localhost:3000"))

                // Product Service (via Eureka with TokenRelay)
                .route("product-service", r -> r
                        .path("/api/v1/products/**")
                        .filters(f -> f
                                .tokenRelay()
                                .modifyRequestBody(String.class, String.class, (exchange, body) -> {
                                    exchange.getRequest().getHeaders()
                                            .getOrEmpty(HttpHeaders.AUTHORIZATION)
                                            .forEach(h -> System.out.println("Authorization = " + h));
                                    return Mono.just("modified body");
                                })
                        )

                        .uri("lb://PRODUCT-SERVICE")
                )

                // User Service (with TokenRelay)
                .route("user-service", r -> r
                        .path("/api/users/**")
                        .filters(f -> f
                                .tokenRelay()
                                .removeRequestHeader("Cookie"))
                        .uri("http://localhost:8082"))

                .route("nextjs-fallback", r -> r
                        .path("/**")
                        .filters(f -> f.preserveHostHeader())
                        .uri("http://localhost:3000"))

                .build();
    }
    @Bean
    public GlobalFilter removeCookiesFilter() {
        return (exchange, chain) -> {
            exchange.getRequest()
                    .mutate()
                    .headers(headers -> headers.remove("Cookie"))
                    .build();
            return chain.filter(exchange);
        };
    }


}