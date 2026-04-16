package com.example.hexagonalextended.application.port.outbound;

import com.example.hexagonalextended.domain.Delivery;

public interface SaveDeliveryPort {
    Delivery save(Delivery delivery);
}
