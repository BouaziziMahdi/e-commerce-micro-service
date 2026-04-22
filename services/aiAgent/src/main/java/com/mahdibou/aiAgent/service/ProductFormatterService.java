package com.mahdibou.aiAgent.service;

import com.mahdibou.aiAgent.dto.ProductResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductFormatterService {

    public String formatProducts(List<ProductResponse> products) {
        if (products == null || products.isEmpty()) {
            return "No products are available.";
        }

        StringBuilder sb = new StringBuilder("Here are the available products:\n\n");

        int index = 1;
        for (ProductResponse product : products) {
            sb.append(index++)
                    .append(". ")
                    .append(nullSafe(product.name()))
                    .append("\n")
                    .append("   - Description: ")
                    .append(nullSafe(product.description()))
                    .append("\n")
                    .append("   - Price: ")
                    .append(product.price() != null ? product.price() : "N/A")
                    .append(" $\n\n");
        }

        return sb.toString().trim();
    }

    public String formatSingleProduct(ProductResponse product) {
        if (product == null) {
            return "Product not found.";
        }

        return """
                Product details:
                                
                - Id: %s
                - Name: %s
                - Description: %s
                - Price: %s $
                """.formatted(
                product.id() != null ? product.id() : "N/A",
                nullSafe(product.name()),
                nullSafe(product.description()),
                product.price() != null ? product.price() : "N/A"
        ).trim();
    }

    private String nullSafe(String value) {
        return value != null ? value : "N/A";
    }
}


