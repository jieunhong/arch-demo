package com.example.clean.usecase.get;

import com.example.clean.entity.Delivery;
import com.example.clean.usecase.DeliveryGateway;
import com.example.clean.usecase.DeliveryResponseModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

// Interactor는 Delivery -> DeliveryResponseModel 변환만 한다.
// 마스킹, 한국어 라벨, 주소 파싱 같은 "표현 규칙"은 전혀 모른다 — Presenter가 안다.
// 덕분에 채널이 늘어나도 이 클래스는 한 글자도 바뀌지 않는다.
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class GetDeliveryByChannelInteractor implements GetDeliveryByChannelUseCase {

    private final DeliveryGateway deliveryGateway;

    @Override
    public void execute(Long id, ChannelGetDeliveryOutputBoundary outputBoundary) {
        Optional<Delivery> delivery = deliveryGateway.findById(id);
        if (delivery.isEmpty()) {
            outputBoundary.notFound(id);
            return;
        }
        outputBoundary.present(DeliveryResponseModel.from(delivery.get()));
    }
}
