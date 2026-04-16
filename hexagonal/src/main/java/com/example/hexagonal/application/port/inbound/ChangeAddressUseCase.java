package com.example.hexagonal.application.port.inbound;

import com.example.hexagonal.domain.Delivery;

public interface ChangeAddressUseCase {
    Delivery changeAddress(ChangeAddressCommand command);
}
