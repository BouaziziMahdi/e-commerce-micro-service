package com.mahdibou.aiAgent.service;

import com.mahdibou.aiAgent.dto.ChatResponse;
import com.mahdibou.aiAgent.security.CurrentUser;
import com.mahdibou.aiAgent.tools.CustomerTools;
import com.mahdibou.aiAgent.tools.OrderTools;
import com.mahdibou.aiAgent.tools.ProductTools;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.function.Supplier;

@Service
@RequiredArgsConstructor
public class AiChatService {

    private static final String SYSTEM_PROMPT = """
            You are an AI assistant specialized only in ecommerce support.

            Rules:
            - Tool results are the only source of truth.
            - If a tool returns formatted text, return it exactly as-is.
            - Do not summarize it.
            - Do not rewrite it.
            - Do not prepend phrases like "The server responded with".
            - Do not output raw JSON unless the user explicitly asks for it.
            - Never invent or omit fields from tool results.
            - If the request is outside ecommerce, politely refuse.
            """;

    private final ChatClient chatClient;
    private final ProductTools productTools;
    private final OrderTools orderTools;
    private final CustomerTools customerTools;

    public ChatResponse chat(String userMessage, CurrentUser currentUser) {
        String normalized = normalize(userMessage);

        if (isProductsIntent(normalized)) {
            return safeCall(
                    productTools::findAllProducts,
                    "Authentication is required to access products.",
                    "You are not allowed to access products.",
                    "Products service is currently unavailable."
            );
        }

        if (isOrdersIntent(normalized)) {
            return safeCall(
                    orderTools::findAllOrders,
                    "Authentication is required to access orders.",
                    "You are not allowed to access orders.",
                    "Orders service is currently unavailable."
            );
        }

        if (isCustomersIntent(normalized)) {
            return safeCall(
                    customerTools::findAllCustomers,
                    "Authentication is required to access customers.",
                    "You are not allowed to access customers.",
                    "Customers service is currently unavailable."
            );
        }

        try {
            String response = chatClient.prompt()
                    .system(SYSTEM_PROMPT)
                    .user(userMessage)
                    .tools(productTools, orderTools, customerTools)
                    .call()
                    .content();

            return new ChatResponse(cleanResponse(response));
        } catch (FeignException.Unauthorized e) {
            return new ChatResponse("Authentication is required to access this resource.");
        } catch (FeignException.Forbidden e) {
            return new ChatResponse("You are not allowed to access this resource.");
        } catch (FeignException.NotFound e) {
            return new ChatResponse("The requested resource was not found.");
        } catch (Exception e) {
            return new ChatResponse("An unexpected error occurred. Please try again later.");
        }
    }

    private ChatResponse safeCall(
            Supplier<String> action,
            String unauthorizedMessage,
            String forbiddenMessage,
            String genericErrorMessage
    ) {
        try {
            return new ChatResponse(action.get());
        } catch (FeignException.Unauthorized e) {
            return new ChatResponse(unauthorizedMessage);
        } catch (FeignException.Forbidden e) {
            return new ChatResponse(forbiddenMessage);
        } catch (FeignException.NotFound e) {
            return new ChatResponse("The requested resource was not found.");
        } catch (Exception e) {
            return new ChatResponse(genericErrorMessage);
        }
    }

    private String normalize(String message) {
        return message == null ? "" : message.toLowerCase().trim();
    }

    private boolean isProductsIntent(String normalized) {
        return normalized.contains("all products")
                || normalized.contains("show products")
                || normalized.contains("products")
                || normalized.contains("hezzni lel products");
    }

    private boolean isOrdersIntent(String normalized) {
        return normalized.contains("all orders")
                || normalized.contains("show orders")
                || normalized.contains("orders");
    }

    private boolean isCustomersIntent(String normalized) {
        return normalized.contains("all customers")
                || normalized.contains("show customers")
                || normalized.contains("customers");
    }

    private String cleanResponse(String response) {
        if (response == null || response.isBlank()) {
            return "No response was generated.";
        }

        return response
                .replace("The server responded with:", "")
                .replace("Here are the results:", "")
                .trim();
    }
}