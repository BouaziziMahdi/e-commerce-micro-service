package com.mahdibou.aiAgent.service;

import com.mahdibou.aiAgent.dto.OrderResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderFormatterService {

    public String formatOrders(List<OrderResponse> orders) {
        if (orders == null || orders.isEmpty()) {
            return "No orders are available.";
        }

        StringBuilder sb = new StringBuilder("Here are the available orders:\n\n");

        int i = 1;
        for (OrderResponse order : orders) {
            sb.append(i++)
                    .append(". Order")
                    .append("\n")
                    .append("   - Id: ").append(order.id() != null ? order.id() : "N/A").append("\n")
                    .append("   - Reference: ").append(value(order.reference())).append("\n")
                    .append("   - Total Amount: ").append(order.totalAmount() != null ? order.totalAmount() : "N/A").append(" $\n")
                    .append("   - Payment Method: ").append(value(order.paymentMethod())).append("\n")
                    .append("   - Customer Id: ").append(value(order.customerId())).append("\n\n");
        }

        return sb.toString().trim();
    }

    public String formatSingleOrder(OrderResponse order) {
        if (order == null) {
            return "Order not found.";
        }

        return """
                Order details:

                - Id: %s
                - Reference: %s
                - Total Amount: %s $
                - Payment Method: %s
                - Customer Id: %s
                """.formatted(
                order.id() != null ? order.id() : "N/A",
                value(order.reference()),
                order.totalAmount() != null ? order.totalAmount() : "N/A",
                value(order.paymentMethod()),
                value(order.customerId())
        ).trim();
    }

    private String value(String value) {
        return value != null && !value.isBlank() ? value : "N/A";
    }
}