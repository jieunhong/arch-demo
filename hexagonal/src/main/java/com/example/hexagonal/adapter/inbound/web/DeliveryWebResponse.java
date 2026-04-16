package com.example.hexagonal.adapter.inbound.web;

import com.example.hexagonal.domain.Delivery;
import com.example.hexagonal.domain.DeliveryStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record DeliveryWebResponse(
        Long id,
        Long orderId,
        Long riderId,
        String address,
        DeliveryStatus status,
        BigDecimal deliveryFee,
        String cancelReason,
        LocalDateTime estimatedArrivalAt,
        LocalDateTime pickedUpAt,
        LocalDateTime deliveredAt,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static DeliveryWebResponse from(Delivery delivery) {
        return new DeliveryWebResponse(
                delivery.id(),
                delivery.orderId(),
                delivery.riderId(),
                delivery.address(),
                delivery.status(),
                delivery.deliveryFee(),
                delivery.cancelReason(),
                delivery.estimatedArrivalAt(),
                delivery.pickedUpAt(),
                delivery.deliveredAt(),
                delivery.createdAt(),
                delivery.updatedAt()
        );
    }
}
