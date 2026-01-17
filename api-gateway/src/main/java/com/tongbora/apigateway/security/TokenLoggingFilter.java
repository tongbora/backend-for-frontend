//package com.tongbora.apigateway.security;
//
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.oauth2.client.ReactiveOAuth2AuthorizedClientService;
//import org.springframework.security.oauth2.client.web.server.ServerOAuth2AuthorizedClientRepository;
//import org.springframework.stereotype.Component;
//import org.springframework.web.server.ServerWebExchange;
//import org.springframework.web.server.WebFilter;
//import org.springframework.web.server.WebFilterChain;
//import reactor.core.publisher.Mono;
//
//@Component
//@RequiredArgsConstructor
//public class TokenLoggingFilter implements WebFilter {
//
//    private final ServerOAuth2AuthorizedClientRepository authorizedClientRepository;
//
//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
//
//        return chain.filter(exchange)
//                .then(Mono.defer(() ->
//                        exchange.getPrincipal()
//                                .cast(Authentication.class)
//                                .flatMap(auth ->
//                                        authorizedClientRepository.loadAuthorizedClient(
//                                                "gateway-client", auth, exchange
//                                        )
//                                )
//                                .doOnNext(client -> {
//                                    if (client != null && client.getClass() != null) {
//                                        System.out.println("===== ACCESS TOKEN =====");
//                                        System.out.println(client.getClass().get);
//                                        System.out.println("========================");
//                                    } else {
//                                        System.out.println("NO ACCESS TOKEN FOUND");
//                                    }
//                                })
//                                .then()
//                ));
//    }
//}
//
//
