package com.example.hexagonalextended.application.port.inbound;

public record CreateDeliveryCommand(
        Long orderId,
        String address
) {
}
