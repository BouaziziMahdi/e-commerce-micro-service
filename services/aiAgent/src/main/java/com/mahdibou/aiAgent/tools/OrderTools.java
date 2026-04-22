package com.mahdibou.aiAgent.tools;

import com.mahdibou.aiAgent.client.OrderClient;
import com.mahdibou.aiAgent.dto.OrderResponse;
import com.mahdibou.aiAgent.service.OrderFormatterService;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderTools {

    private final OrderClient orderClient;
    private final OrderFormatterService orderFormatterService;

    @Tool(description = "Get all orders from the ecommerce system. Returns fully formatted order text.")
    public String findAllOrders() {
        log.info("AI tool called: findAllOrders");
        try {
            List<OrderResponse> orders = orderClient.findAllOrders();
            return orderFormatterService.formatOrders(orders);
        } catch (FeignException.Forbidden e) {
            log.error("Forbidden while retrieving orders", e);
            return "You are not allowed to access orders.";
        } catch (FeignException.Unauthorized e) {
            log.error("Unauthorized while retrieving orders", e);
            return "Authentication is required to access orders.";
        } catch (Exception e) {
            log.error("Unexpected error while retrieving orders", e);
            return "The orders service is currently unavailable.";
        }
    }

    @Tool(description = "Get order details by order id.")
    public String findOrderById(Integer orderId) {
        log.info("AI tool called: findOrderById orderId={}", orderId);
        try {
            OrderResponse order = orderClient.findOrderById(orderId);
            return orderFormatterService.formatSingleOrder(order);
        } catch (FeignException.NotFound e) {
            log.error("Order not found {}", orderId, e);
            return "Order not found.";
        } catch (FeignException.Forbidden e) {
            log.error("Forbidden while retrieving order {}", orderId, e);
            return "You are not allowed to access this order.";
        } catch (FeignException.Unauthorized e) {
            log.error("Unauthorized while retrieving order {}", orderId, e);
            return "Authentication is required to access this order.";
        } catch (Exception e) {
            log.error("Unexpected error while retrieving order {}", orderId, e);
            return "The orders service is currently unavailable.";
        }
    }
}