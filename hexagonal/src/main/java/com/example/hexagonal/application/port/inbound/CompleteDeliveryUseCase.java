package com.example.hexagonal.application.port.inbound;

import com.example.hexagonal.domain.Delivery;

// "배달 완료" 유스케이스. 전이 + 결제 확정 + 라이더 포인트 + 알림을 오케스트레이션하지만,
// 구현은 포트만 조합한다. Service는 SMS 라이브러리도, PG SDK도 알지 못한다.
public interface CompleteDeliveryUseCase {
    Delivery complete(Long deliveryId);
}
