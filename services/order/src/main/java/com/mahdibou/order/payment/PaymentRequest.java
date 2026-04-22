package com.mahdibou.order.payment;



import com.mahdibou.order.customer.Customer;

import java.math.BigDecimal;


public record PaymentRequest(
        BigDecimal amount,
        PaymentMethod paymentMethod,
        Integer orderId,
        String orderReference,
        Customer customer
) {
}