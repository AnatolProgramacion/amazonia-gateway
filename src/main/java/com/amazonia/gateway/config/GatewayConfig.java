package com.amazonia.gateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Value("${amazonia.frontend-url}")
    private String frontendUrl;

    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("backend", r -> r
                        .path("/api/**")
                        .uri("http://localhost:8081"))
                .route("images", r -> r
                        .path("/images/**")
                        .uri("http://localhost:8081"))
                .route("frontend", r -> r
                        .path("/**")
                        .uri(frontendUrl))
                .build();
    }
}
