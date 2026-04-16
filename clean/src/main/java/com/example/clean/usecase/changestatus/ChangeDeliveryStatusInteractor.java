package com.example.clean.usecase.changestatus;

import com.example.clean.entity.Delivery;
import com.example.clean.usecase.DeliveryGateway;
import com.example.clean.usecase.DeliveryResponseModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ChangeDeliveryStatusInteractor implements ChangeDeliveryStatusUseCase {

    private final DeliveryGateway deliveryGateway;
    private final ChangeDeliveryStatusOutputBoundary outputBoundary;

    @Override
    @Transactional
    public void execute(ChangeDeliveryStatusRequestModel request) {
        Optional<Delivery> current = deliveryGateway.findById(request.id());
        if (current.isEmpty()) {
            outputBoundary.notFound(request.id());
            return;
        }
        Delivery updated = deliveryGateway.save(
                current.get().changeStatus(request.status(), request.riderId())
        );
        outputBoundary.present(DeliveryResponseModel.from(updated));
    }
}
