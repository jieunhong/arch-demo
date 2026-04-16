package com.example.hexagonalextended.application.port.inbound;

import com.example.hexagonalextended.domain.Delivery;

// Inbound Port: 외부(웹 어댑터 등)가 애플리케이션에 요청하는 창구.
// "배달을 생성한다"는 유스케이스 하나의 계약.
public interface CreateDeliveryUseCase {
    Delivery create(CreateDeliveryCommand command);
}
