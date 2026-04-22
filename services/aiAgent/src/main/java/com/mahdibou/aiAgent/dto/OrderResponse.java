package com.mahdibou.aiAgent.dto;


import java.math.BigDecimal;

public record OrderResponse(
        Integer id,
        String reference,
        BigDecimal totalAmount,
        String paymentMethod,
        String customerId
) {
}
