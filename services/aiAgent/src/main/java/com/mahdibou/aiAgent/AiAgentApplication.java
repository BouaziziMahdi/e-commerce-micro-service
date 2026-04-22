package com.mahdibou.aiAgent;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableFeignClients
public class AiAgentApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiAgentApplication.class, args);
    }

    @Bean
    CommandLineRunner testProps(
            @Value("${application.config.customer-url:NOT_FOUND}") String customerUrl,
            @Value("${application.config.product-url:NOT_FOUND}") String productUrl,
            @Value("${application.config.order-url:NOT_FOUND}") String orderUrl
    ) {
        return args -> {
            System.out.println("customerUrl = " + customerUrl);
            System.out.println("productUrl = " + productUrl);
            System.out.println("orderUrl = " + orderUrl);
        };
    }
}
