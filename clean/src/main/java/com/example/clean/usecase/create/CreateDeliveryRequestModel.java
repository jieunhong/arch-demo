package com.example.clean.usecase.create;

public record CreateDeliveryRequestModel(
        Long orderId,
        String address
) {
}
