package com.example.clean.framework.web;

import com.example.clean.entity.DeliveryStatus;

public record ChangeStatusHttpRequest(
        DeliveryStatus status,
        Long riderId
) {
}
