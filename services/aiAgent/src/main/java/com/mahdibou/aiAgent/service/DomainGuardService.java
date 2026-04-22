package com.mahdibou.aiAgent.service;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DomainGuardService {

    private static final List<String> ECOMMERCE_KEYWORDS = List.of(
            "product", "products", "catalog", "item", "price", "stock", "availability",
            "order", "orders", "payment", "payments", "checkout", "cart",
            "customer", "customers", "profile", "account",
            "delivery", "shipping", "shipment", "invoice", "refund", "notification",
            "produit", "produits", "commande", "commandes", "paiement", "client", "livraison"
    );

    public boolean isEcommerceRelated(String message) {
        String normalized = message == null ? "" : message.toLowerCase();
        return ECOMMERCE_KEYWORDS.stream().anyMatch(normalized::contains);
    }
}