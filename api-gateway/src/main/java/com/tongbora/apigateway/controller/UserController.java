package com.tongbora.apigateway.controller;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.*;
import java.util.stream.Collectors;

@RestController
public class UserController {

    @GetMapping("/api/me")
    public Mono<Map<String, Object>> getCurrentUser(@AuthenticationPrincipal OidcUser user) {
        if (user == null) {
            // Not logged in
            return Mono.empty();
        }

        // Extract claims
        Map<String, Object> claims = user.getClaims();

        // Build response
        Map<String, Object> info = new HashMap<>();
        info.put("username", claims.getOrDefault("preferred_username", claims.get("sub"))); // fallback to sub
        info.put("email", claims.getOrDefault("email", null));
        info.put("roles", user.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList()));

        System.out.println("Current User Info: " + info); // log for debug

        return Mono.just(info);
    }
}
