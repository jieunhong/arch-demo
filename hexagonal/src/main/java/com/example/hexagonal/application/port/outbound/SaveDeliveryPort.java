package com.example.hexagonal.application.port.outbound;

import com.example.hexagonal.domain.Delivery;

public interface SaveDeliveryPort {
    Delivery save(Delivery delivery);
}
