package com.example.hexagonal.adapter.inbound.web;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreateDeliveryWebRequest(
        Long orderId,
        String address,
        BigDecimal deliveryFee,
        LocalDateTime estimatedArrivalAt
) {
}
