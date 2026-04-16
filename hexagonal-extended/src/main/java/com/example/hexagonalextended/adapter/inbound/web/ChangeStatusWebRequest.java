package com.example.hexagonalextended.adapter.inbound.web;

import com.example.hexagonalextended.domain.DeliveryStatus;

public record ChangeStatusWebRequest(
        DeliveryStatus status,
        Long riderId
) {
}
