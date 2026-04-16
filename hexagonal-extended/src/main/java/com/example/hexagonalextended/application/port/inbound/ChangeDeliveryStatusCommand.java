package com.example.hexagonalextended.application.port.inbound;

import com.example.hexagonalextended.domain.DeliveryStatus;

public record ChangeDeliveryStatusCommand(
        Long id,
        DeliveryStatus status,
        Long riderId
) {
}
