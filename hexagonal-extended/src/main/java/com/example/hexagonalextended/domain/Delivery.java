package com.example.hexagonalextended.domain;

import java.time.LocalDateTime;

// 순수 도메인 모델.
// JPA, Spring, 어떤 프레임워크 어노테이션도 붙지 않는다.
// 이 모델은 DB가 바뀌든 웹 프레임워크가 바뀌든 그대로 살아남는다.
public record Delivery(
        Long id,
        Long orderId,
        Long riderId,
        String address,
        DeliveryStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static Delivery create(Long orderId, String address) {
        LocalDateTime now = LocalDateTime.now();
        return new Delivery(null, orderId, null, address, DeliveryStatus.PENDING, now, now);
    }

    public Delivery changeStatus(DeliveryStatus next, Long nextRiderId) {
        return new Delivery(
                id,
                orderId,
                nextRiderId != null ? nextRiderId : riderId,
                address,
                next,
                createdAt,
                LocalDateTime.now()
        );
    }
}
