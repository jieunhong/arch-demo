package com.example.hexagonal.application.port.inbound;

public record ChangeAddressCommand(
        Long deliveryId,
        String address
) {
}
