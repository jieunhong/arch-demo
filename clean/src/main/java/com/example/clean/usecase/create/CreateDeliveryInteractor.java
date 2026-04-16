package com.example.clean.usecase.create;

import com.example.clean.entity.Delivery;
import com.example.clean.usecase.DeliveryGateway;
import com.example.clean.usecase.DeliveryResponseModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Interactor: Application Business Rules.
// Input Boundary를 구현하고, Gateway로 영속성 질의, Output Boundary로 결과를 내보낸다.
// 어느 방향으로도 프레임워크나 DB를 직접 모른다.
@Service
@RequiredArgsConstructor
public class CreateDeliveryInteractor implements CreateDeliveryUseCase {

    private final DeliveryGateway deliveryGateway;
    private final CreateDeliveryOutputBoundary outputBoundary;

    @Override
    @Transactional
    public void execute(CreateDeliveryRequestModel request) {
        Delivery saved = deliveryGateway.save(Delivery.create(request.orderId(), request.address()));
        outputBoundary.present(DeliveryResponseModel.from(saved));
    }
}
