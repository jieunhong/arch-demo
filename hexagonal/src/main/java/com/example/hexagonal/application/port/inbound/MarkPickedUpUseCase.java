package com.example.hexagonal.application.port.inbound;

import com.example.hexagonal.domain.Delivery;

public interface MarkPickedUpUseCase {
    Delivery markPickedUp(Long deliveryId);
}
