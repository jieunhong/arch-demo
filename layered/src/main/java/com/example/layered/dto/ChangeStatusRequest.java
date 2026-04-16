package com.example.layered.dto;

import com.example.layered.domain.DeliveryStatus;

public record ChangeStatusRequest(
        DeliveryStatus status,
        Long riderId
) {
}
