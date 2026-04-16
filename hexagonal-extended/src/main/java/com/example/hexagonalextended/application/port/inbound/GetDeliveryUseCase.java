package com.example.hexagonalextended.application.port.inbound;

import com.example.hexagonalextended.domain.Delivery;

import java.util.List;

public interface GetDeliveryUseCase {
    Delivery get(Long id);
    List<Delivery> list();
}
