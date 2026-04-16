package com.example.hexagonal.application.port.inbound;

import com.example.hexagonal.domain.Delivery;

public interface ReassignRiderUseCase {
    Delivery reassign(ReassignRiderCommand command);
}
