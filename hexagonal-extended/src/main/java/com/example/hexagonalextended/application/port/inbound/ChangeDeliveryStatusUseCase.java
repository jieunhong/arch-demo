package com.example.hexagonalextended.application.port.inbound;

import com.example.hexagonalextended.domain.Delivery;

public interface ChangeDeliveryStatusUseCase {
    Delivery changeStatus(ChangeDeliveryStatusCommand command);
}
