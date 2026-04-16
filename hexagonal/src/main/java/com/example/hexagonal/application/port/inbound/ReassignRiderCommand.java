package com.example.hexagonal.application.port.inbound;

public record ReassignRiderCommand(
        Long deliveryId,
        Long newRiderId,
        String reason
) {
}
