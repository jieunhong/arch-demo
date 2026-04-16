package com.example.clean.usecase.changestatus;

import com.example.clean.entity.DeliveryStatus;

public record ChangeDeliveryStatusRequestModel(
        Long id,
        DeliveryStatus status,
        Long riderId
) {
}
