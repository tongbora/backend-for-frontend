package com.tongbora.apigateway.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.web.server.authentication.logout.RedirectServerLogoutSuccessHandler;
import org.springframework.security.web.server.authentication.logout.ServerLogoutSuccessHandler;

import java.net.URI;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {

        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)

                .authorizeExchange(ex -> ex

                        // Public static & frontend resources
                        .pathMatchers(
                                "/",
                                "/favicon.ico",
                                "/public/**",
                                "/_next/**",
                                "/static/**"
                        ).permitAll()

                        .pathMatchers("/api/me").authenticated()

                        // OAuth endpoints
                        .pathMatchers(
                                "/oauth2/**",
                                "/login/oauth2/**",
                                "/logout"
                        ).permitAll()

                        // Protected BFF APIs
                        .pathMatchers("/api/v1/products/**").authenticated()
                        .pathMatchers("/api/users/**").authenticated()

                        // verything else
                        .anyExchange().authenticated()
                )

                // OAuth2 Client Login (REQUIRED)
                .oauth2Login(Customizer.withDefaults())

                // Logout
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessHandler(logoutSuccessHandler())
                )

                .build();
    }

    @Bean
    public ServerLogoutSuccessHandler logoutSuccessHandler() {
        RedirectServerLogoutSuccessHandler handler =
                new RedirectServerLogoutSuccessHandler();
        handler.setLogoutSuccessUrl(URI.create("/"));
        return handler;
    }
}





