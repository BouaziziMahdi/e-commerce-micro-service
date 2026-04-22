package com.mahdibou.aiAgent.tools;

import com.mahdibou.aiAgent.client.CustomerClient;
import com.mahdibou.aiAgent.dto.CustomerResponse;
import com.mahdibou.aiAgent.service.CustomerFormatterService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class CustomerTools {

    private final CustomerClient customerClient;
    private final CustomerFormatterService customerFormatterService;

    @Tool(description = "Get all customers from the ecommerce system. Returns fully formatted customer text.")
    public String findAllCustomers() {
        log.info("AI tool called: findAllCustomers");
        List<CustomerResponse> customers = customerClient.findAllCustomers();
        return customerFormatterService.formatCustomers(customers);
    }

    @Tool(description = "Get customer details by customer id. Returns fully formatted customer text.")
    public String findCustomerById(String customerId) {
        log.info("AI tool called: findCustomerById customerId={}", customerId);
        CustomerResponse customer = customerClient.findCustomerById(customerId);
        return customerFormatterService.formatSingleCustomer(customer);
    }

    @Tool(description = "Check whether a customer exists by customer id. Returns fully formatted existence text.")
    public String existsById(String customerId) {
        log.info("AI tool called: existsById customerId={}", customerId);
        Boolean exists = customerClient.existsById(customerId);
        return customerFormatterService.formatCustomerExists(customerId, exists);
    }
}