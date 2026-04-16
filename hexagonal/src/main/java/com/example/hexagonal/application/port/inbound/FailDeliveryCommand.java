package com.example.hexagonal.application.port.inbound;

public record FailDeliveryCommand(
        Long deliveryId,
        String reason
) {
}
