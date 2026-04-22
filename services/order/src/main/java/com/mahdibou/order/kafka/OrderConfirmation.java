package com.mahdibou.order.kafka;

import com.mahdibou.order.customer.Customer;
import com.mahdibou.order.payment.PaymentMethod;
import com.mahdibou.order.product.PurchaseResponse;

import java.math.BigDecimal;
import java.util.List;

public record OrderConfirmation (
        String orderReference,
        BigDecimal totalAmount,
        PaymentMethod paymentMethod,
        Customer customer,
        List<PurchaseResponse> products

) {
}
