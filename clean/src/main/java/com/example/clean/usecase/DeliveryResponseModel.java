package com.example.clean.usecase;

import com.example.clean.entity.Delivery;
import com.example.clean.entity.DeliveryStatus;

import java.time.LocalDateTime;

// UseCase 계층이 바깥으로 내보내는 출력 모델(Response Model).
// Entity를 그대로 내보내지 않고, 경계를 넘을 땐 UseCase 전용 모델로 옮긴다.
public record DeliveryResponseModel(
        Long id,
        Long orderId,
        Long riderId,
        String address,
        DeliveryStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static DeliveryResponseModel from(Delivery delivery) {
        return new DeliveryResponseModel(
                delivery.id(),
                delivery.orderId(),
                delivery.riderId(),
                delivery.address(),
                delivery.status(),
                delivery.createdAt(),
                delivery.updatedAt()
        );
    }
}
