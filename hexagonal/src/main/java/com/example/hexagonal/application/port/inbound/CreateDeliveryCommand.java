package com.example.hexagonal.application.port.inbound;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreateDeliveryCommand(
        Long orderId,
        String address,
        BigDecimal deliveryFee,
        LocalDateTime estimatedArrivalAt
) {
}
