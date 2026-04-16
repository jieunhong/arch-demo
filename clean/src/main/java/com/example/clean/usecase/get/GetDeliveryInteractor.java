package com.example.clean.usecase.get;

import com.example.clean.entity.Delivery;
import com.example.clean.usecase.DeliveryGateway;
import com.example.clean.usecase.DeliveryResponseModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class GetDeliveryInteractor implements GetDeliveryUseCase {

    private final DeliveryGateway deliveryGateway;
    private final GetDeliveryOutputBoundary outputBoundary;

    @Override
    public void getOne(Long id) {
        Optional<Delivery> delivery = deliveryGateway.findById(id);
        if (delivery.isEmpty()) {
            outputBoundary.notFound(id);
            return;
        }
        outputBoundary.presentOne(DeliveryResponseModel.from(delivery.get()));
    }

    @Override
    public void getAll() {
        List<DeliveryResponseModel> responses = deliveryGateway.findAll().stream()
                .map(DeliveryResponseModel::from)
                .toList();
        outputBoundary.presentAll(responses);
    }
}
