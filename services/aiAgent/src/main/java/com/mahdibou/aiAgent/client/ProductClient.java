package com.mahdibou.aiAgent.client;


import com.mahdibou.aiAgent.dto.ProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(
        name = "product-service",
        contextId = "productClient",
        url = "${application.config.product-url}"
)
public interface ProductClient {

    @GetMapping
    List<ProductResponse> findAllProducts();

    @GetMapping("/{product-id}")
    ProductResponse findProductById(@PathVariable("product-id") Integer productId);
}