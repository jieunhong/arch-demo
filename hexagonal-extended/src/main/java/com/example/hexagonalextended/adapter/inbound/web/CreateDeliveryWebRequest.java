package com.example.hexagonalextended.adapter.inbound.web;

public record CreateDeliveryWebRequest(
        Long orderId,
        String address
) {
}
