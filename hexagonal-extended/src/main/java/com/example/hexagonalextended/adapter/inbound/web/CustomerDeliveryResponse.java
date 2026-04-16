package com.example.hexagonalextended.adapter.inbound.web;

import com.example.hexagonalextended.domain.Delivery;

import java.time.LocalDateTime;

// 고객용 응답 DTO.
// - riderId는 마스킹 ("42" -> "r***42")
// - 내부 상태 코드는 그대로 노출되지만, 라벨은 없음 (상태 문자열만)
// - 감사 로그 같은 내부 필드는 없음
public record CustomerDeliveryResponse(
        Long id,
        Long orderId,
        String riderIdMasked,
        String address,
        String status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    // [PAIN POINT 1] 마스킹 규칙이 이 DTO의 static 메서드에 묶여 있습니다.
    // 같은 riderId를 라이더용에서는 숨기고, 관리자용에서는 원본으로 노출해야 합니다.
    // 규칙이 "뒤 4자리만 보이기"로 바뀐다면 여기 한 곳만 고치면 되지만,
    // 만약 정산 CSV, webhook에서도 마스킹이 필요해지면 복붙이 시작됩니다.
    public static CustomerDeliveryResponse from(Delivery delivery) {
        return new CustomerDeliveryResponse(
                delivery.id(),
                delivery.orderId(),
                maskRiderId(delivery.riderId()),
                delivery.address(),
                delivery.status() == null ? null : delivery.status().name(),
                delivery.createdAt(),
                delivery.updatedAt()
        );
    }

    private static String maskRiderId(Long riderId) {
        if (riderId == null) {
            return null;
        }
        String raw = String.valueOf(riderId);
        if (raw.length() <= 2) {
            return "r***" + raw;
        }
        return "r***" + raw.substring(raw.length() - 2);
    }
}
