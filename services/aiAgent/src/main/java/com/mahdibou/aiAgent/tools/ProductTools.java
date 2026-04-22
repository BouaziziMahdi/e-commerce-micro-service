package com.mahdibou.aiAgent.tools;

import com.mahdibou.aiAgent.client.ProductClient;
import com.mahdibou.aiAgent.dto.ProductResponse;
import com.mahdibou.aiAgent.service.ProductFormatterService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;
import com.mahdibou.aiAgent.client.ProductClient;
import com.mahdibou.aiAgent.dto.ProductResponse;
import com.mahdibou.aiAgent.service.ProductFormatterService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class ProductTools {

    private final ProductClient productClient;
    private final ProductFormatterService productFormatterService;

    @Tool(description = "Get all products from the ecommerce catalog. Returns fully formatted product text.")
    public String findAllProducts() {
        log.info("AI tool called: findAllProducts");
        List<ProductResponse> products = productClient.findAllProducts();
        return productFormatterService.formatProducts(products);
    }

    @Tool(description = "Get product details by product id. Returns fully formatted product text.")
    public String findProductById(Integer productId) {
        log.info("AI tool called: findProductById productId={}", productId);
        ProductResponse product = productClient.findProductById(productId);
        return productFormatterService.formatSingleProduct(product);
    }
}