package com.example.clean.entity;

import java.time.LocalDateTime;

// Enterprise Business Rules 계층 - 가장 안쪽.
// 기업 전체에서 통용되는 도메인 규칙. 프레임워크, DB, UI와 완전히 독립.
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
