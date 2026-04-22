package com.mahdibou.gateway;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
@Configuration
public class GatewayRoutesConfig {

    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
        return builder.routes()

                .route("customer-service", r -> r
                        .path("/api/v1/customers", "/api/v1/customers/**")
                        .uri("lb://CUSTOMER-SERVICE"))

                .route("order-service", r -> r
                        .path("/api/v1/orders", "/api/v1/orders/**")
                        .uri("lb://ORDER-SERVICE"))

                .route("product-service", r -> r
                        .path("/api/v1/products", "/api/v1/products/**")
                        .uri("lb://PRODUCT-SERVICE"))

                .route("payment-service", r -> r
                        .path("/api/v1/payments", "/api/v1/payments/**")
                        .uri("lb://PAYMENT-SERVICE"))

                .build();
    }
}