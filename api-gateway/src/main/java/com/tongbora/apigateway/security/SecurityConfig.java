package com.tongbora.apigateway.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.web.server.authentication.RedirectServerAuthenticationSuccessHandler;
import org.springframework.security.web.server.authentication.logout.RedirectServerLogoutSuccessHandler;
import org.springframework.security.web.server.authentication.logout.ServerLogoutSuccessHandler;

import java.net.URI;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {

        http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)

                .authorizeExchange(exchange -> exchange
                        // Public routes (Next.js static files, home page)
                        .pathMatchers("/", "/favicon.ico", "/public/**", "/_next/**", "/static/**").permitAll()

                        // API routes require authentication
                        // Protected APIs (BFF)
                        .pathMatchers("/api/v1/products/**").authenticated()
                        .pathMatchers(HttpMethod.GET, "/api/v1/products/**").authenticated()
                        .pathMatchers(HttpMethod.GET, "products/**").authenticated()

                        .pathMatchers("/api/users/**").authenticated()

                        .pathMatchers(
                                "/oauth2/**",
                                "/login/oauth2/**",
                                "/logout"
                        ).permitAll()

                        // All other requests require authentication
                        .anyExchange().authenticated()
                )

                // OAuth2 Login (redirects to Authorization Server)
                .oauth2Login(oauth2 -> oauth2
                        .authenticationSuccessHandler(
                                new RedirectServerAuthenticationSuccessHandler("/products")
                        )
                )
                .oauth2Client(oauth2 -> {})

                // Logout configuration
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessHandler(logoutSuccessHandler())
                );


        return http.build();
    }

    @Bean
    public ServerLogoutSuccessHandler logoutSuccessHandler() {
        RedirectServerLogoutSuccessHandler handler = new RedirectServerLogoutSuccessHandler();
        handler.setLogoutSuccessUrl(URI.create("/"));
        return handler;
    }
}




