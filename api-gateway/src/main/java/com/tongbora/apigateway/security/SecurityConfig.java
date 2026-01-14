package com.tongbora.apigateway.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {

        http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)

                .authorizeExchange(ex -> ex
                        // Public routes
                        .pathMatchers("/", "/favicon.ico", "/public/**").permitAll()

                        // Product API (secured)
                        .pathMatchers("/api/v1/products/**").authenticated()

                        // User API (secured)
                        .pathMatchers("/api/users/**").authenticated()

                        .anyExchange().authenticated()
                )
//                .oauth2Login()

                // Resource Server (validate JWT)
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(Customizer.withDefaults())
                );

        return http.build();
    }
}




