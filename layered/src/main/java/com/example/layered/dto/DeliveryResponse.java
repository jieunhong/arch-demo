package com.example.layered.dto;

import com.example.layered.domain.Delivery;
import com.example.layered.domain.DeliveryStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record DeliveryResponse(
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
    public static DeliveryResponse from(Delivery delivery) {
        return new DeliveryResponse(
                delivery.getId(),
                delivery.getOrderId(),
                delivery.getRiderId(),
                delivery.getAddress(),
                delivery.getStatus(),
                delivery.getDeliveryFee(),
                delivery.getCancelReason(),
                delivery.getEstimatedArrivalAt(),
                delivery.getPickedUpAt(),
                delivery.getDeliveredAt(),
                delivery.getCreatedAt(),
                delivery.getUpdatedAt()
        );
    }
}