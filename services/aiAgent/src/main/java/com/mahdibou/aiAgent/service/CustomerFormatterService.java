package com.mahdibou.aiAgent.service;

import com.mahdibou.aiAgent.dto.CustomerResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerFormatterService {

    public String formatCustomers(List<CustomerResponse> customers) {
        if (customers == null || customers.isEmpty()) {
            return "No customers are available.";
        }

        StringBuilder sb = new StringBuilder("Here are the available customers:\n\n");

        int i = 1;
        for (CustomerResponse customer : customers) {
            sb.append(i++)
                    .append(". Customer")
                    .append("\n")
                    .append("   - Id: ").append(value(customer.id())).append("\n")
                    .append("   - First Name: ").append(value(customer.firstname())).append("\n")
                    .append("   - Last Name: ").append(value(customer.lastname())).append("\n")
                    .append("   - Email: ").append(value(customer.email())).append("\n\n");
        }

        return sb.toString().trim();
    }

    public String formatSingleCustomer(CustomerResponse customer) {
        if (customer == null) {
            return "Customer not found.";
        }

        return """
                Customer details:

                - Id: %s
                - First Name: %s
                - Last Name: %s
                - Email: %s
                """.formatted(
                value(customer.id()),
                value(customer.firstname()),
                value(customer.lastname()),
                value(customer.email())
        ).trim();
    }

    public String formatCustomerExists(String customerId, Boolean exists) {
        return """
                Customer existence check:

                - Customer Id: %s
                - Exists: %s
                """.formatted(
                customerId != null ? customerId : "N/A",
                exists != null && exists ? "Yes" : "No"
        ).trim();
    }

    private String value(String value) {
        return value != null && !value.isBlank() ? value : "N/A";
    }
}