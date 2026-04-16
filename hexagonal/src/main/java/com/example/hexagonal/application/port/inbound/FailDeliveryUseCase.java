package com.example.hexagonal.application.port.inbound;

import com.example.hexagonal.domain.Delivery;

public interface FailDeliveryUseCase {
    Delivery fail(FailDeliveryCommand command);
}
