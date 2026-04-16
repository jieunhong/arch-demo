package com.example.hexagonal.application.port.inbound;

public record CancelDeliveryCommand(
        Long deliveryId,
        String reason
) {
}
