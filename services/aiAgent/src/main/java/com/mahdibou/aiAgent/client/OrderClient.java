package com.mahdibou.aiAgent.client;


import com.mahdibou.aiAgent.dto.OrderResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(
        name = "order-service",
        contextId = "orderClient",
        url = "${application.config.order-url}"
)
public interface OrderClient {

    @GetMapping
    List<OrderResponse> findAllOrders();

    @GetMapping("/{order-id}")
    OrderResponse findOrderById(@PathVariable("order-id") Integer orderId);
}