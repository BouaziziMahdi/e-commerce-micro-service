package com.mahdibou.aiAgent.tools;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.mahdibou.aiAgent.client.OrderClient;
import com.mahdibou.aiAgent.dto.OrderResponse;
import com.mahdibou.aiAgent.security.CurrentUser;
import com.mahdibou.aiAgent.service.OrderFormatterService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class SecureOrderTools {

    private final OrderClient orderClient;
    private final OrderFormatterService orderFormatterService;

    @Tool(description = "Get all orders")
    public String findAllOrders() {
        log.info("AI tool called: findAllOrders");
        List<OrderResponse> orders = orderClient.findAllOrders();
        return orderFormatterService.formatOrders(orders);
    }

    @Tool(description = "Get order details by order id")
    public String findOrderById(Integer orderId) {
        log.info("AI tool called: findOrderById orderId={}", orderId);
        OrderResponse order = orderClient.findOrderById(orderId);
        return orderFormatterService.formatSingleOrder(order);
    }
}