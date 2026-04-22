package com.mahdibou.aiAgent.client;


import com.mahdibou.aiAgent.dto.CustomerResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(
        name = "customer-service",
        contextId = "customerClient",
        url = "${application.config.customer-url}"
)
public interface CustomerClient {

    @GetMapping
    List<CustomerResponse> findAllCustomers();

    @GetMapping("/{customer-id}")
    CustomerResponse findCustomerById(@PathVariable("customer-id") String customerId);

    @GetMapping("/exists/{customer-id}")
    Boolean existsById(@PathVariable("customer-id") String customerId);
}