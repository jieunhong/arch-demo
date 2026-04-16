package com.example.hexagonal.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// 순수 도메인 모델.
// JPA, Spring, 어떤 프레임워크 어노테이션도 없다.
// 상태 전이 규칙은 "도메인이 스스로" 지킨다 — Service에서 if-else로 깔리지 않는다.
public record Delivery(
        Long id,
        Long orderId,
        Long riderId,
        String address,
        DeliveryStatus status,
        BigDecimal deliveryFee,
        String cancelReason,
        LocalDateTime estimatedArrivalAt,
        LocalDateTime pickedUpAt,
        LocalDateTime deliveredAt,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static Delivery create(Long orderId, String address, BigDecimal deliveryFee, LocalDateTime estimatedArrivalAt) {
        LocalDateTime now = LocalDateTime.now();
        return new Delivery(
                null, orderId, null, address, DeliveryStatus.PENDING,
                deliveryFee, null, estimatedArrivalAt, null, null, now, now
        );
    }

    public Delivery assignTo(Long newRiderId) {
        require(status == DeliveryStatus.PENDING, "배차는 PENDING 상태에서만 가능합니다. 현재=" + status);
        return copyWith(newRiderId, DeliveryStatus.ASSIGNED, cancelReason, pickedUpAt, deliveredAt, address);
    }

    public Delivery reassignTo(Long newRiderId) {
        require(status == DeliveryStatus.ASSIGNED, "재배차는 ASSIGNED 상태에서만 가능합니다. 현재=" + status);
        return copyWith(newRiderId, DeliveryStatus.ASSIGNED, cancelReason, pickedUpAt, deliveredAt, address);
    }

    public Delivery markPickedUp() {
        require(status == DeliveryStatus.ASSIGNED, "픽업은 ASSIGNED 상태에서만 가능합니다. 현재=" + status);
        LocalDateTime now = LocalDateTime.now();
        return copyWith(riderId, DeliveryStatus.PICKED_UP, cancelReason, now, deliveredAt, address);
    }

    public Delivery markDelivered() {
        require(status == DeliveryStatus.PICKED_UP, "배달 완료는 PICKED_UP 상태에서만 가능합니다. 현재=" + status);
        LocalDateTime now = LocalDateTime.now();
        return copyWith(riderId, DeliveryStatus.DELIVERED, cancelReason, pickedUpAt, now, address);
    }

    public Delivery markFailed(String reason) {
        require(status == DeliveryStatus.ASSIGNED || status == DeliveryStatus.PICKED_UP,
                "FAILED 처리는 ASSIGNED/PICKED_UP 상태에서만 가능합니다. 현재=" + status);
        return copyWith(riderId, DeliveryStatus.FAILED, reason, pickedUpAt, deliveredAt, address);
    }

    public Delivery markCancelled(String reason) {
        require(cancellable(), "취소할 수 없는 상태입니다. 현재=" + status);
        return copyWith(riderId, DeliveryStatus.CANCELLED, reason, pickedUpAt, deliveredAt, address);
    }

    public boolean cancellable() {
        return status == DeliveryStatus.PENDING
                || status == DeliveryStatus.ASSIGNED
                || status == DeliveryStatus.PICKED_UP;
    }

    public Delivery changeAddress(String newAddress) {
        require(status == DeliveryStatus.PENDING, "주소 변경은 PENDING 상태에서만 가능합니다. 현재=" + status);
        return copyWith(riderId, status, cancelReason, pickedUpAt, deliveredAt, newAddress);
    }

    private Delivery copyWith(
            Long riderId,
            DeliveryStatus status,
            String cancelReason,
            LocalDateTime pickedUpAt,
            LocalDateTime deliveredAt,
            String address
    ) {
        return new Delivery(
                id, orderId, riderId, address, status,
                deliveryFee, cancelReason, estimatedArrivalAt, pickedUpAt, deliveredAt,
                createdAt, LocalDateTime.now()
        );
    }

    private static void require(boolean condition, String message) {
        if (!condition) throw new IllegalStateException(message);
    }
}
