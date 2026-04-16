package com.example.clean.usecase.delete;

import com.example.clean.usecase.DeliveryGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteDeliveryInteractor implements DeleteDeliveryUseCase {

    private final DeliveryGateway deliveryGateway;

    @Override
    @Transactional
    public void execute(Long id) {
        deliveryGateway.deleteById(id);
    }
}
