package com.example.clean.adapter.presenter.admin;

import com.example.clean.entity.DeliveryStatus;

import java.time.LocalDateTime;

public record AdminDeliveryViewModel(
        Long id,
        Long orderId,
        Long riderId,
        String address,
        DeliveryStatus status,
        String auditId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
