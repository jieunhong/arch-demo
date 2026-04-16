package com.example.clean.framework.web;

public record CreateDeliveryHttpRequest(
        Long orderId,
        String address
) {
}
