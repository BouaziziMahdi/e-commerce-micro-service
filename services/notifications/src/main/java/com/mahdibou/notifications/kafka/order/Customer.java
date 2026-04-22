package com.mahdibou.notifications.kafka.order;

public record Customer(
        String id,
        String firstname,
        String lastname,
        String email
) {

}
