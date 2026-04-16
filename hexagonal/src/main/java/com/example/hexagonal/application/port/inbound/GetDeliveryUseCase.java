package com.example.hexagonal.application.port.inbound;

import com.example.hexagonal.domain.Delivery;

import java.util.List;

public interface GetDeliveryUseCase {
    Delivery get(Long id);
    List<Delivery> list();
}
