package com.example.layered.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreateDeliveryRequest(
        Long orderId,
        String address,
        BigDecimal deliveryFee,
        LocalDateTime estimatedArrivalAt
) {
}