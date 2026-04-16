package com.example.hexagonalextended.adapter.inbound.web;

import com.example.hexagonalextended.domain.DeliveryStatus;

import java.time.LocalDateTime;

// 관리자용 응답 DTO.
// - riderId는 원본 그대로
// - 내부 상태 코드(DeliveryStatus) 그대로 노출
// - 감사 로그 ID 포함
public record AdminDeliveryResponse(
        Long id,
        Long orderId,
        Long riderId,
        String address,
        DeliveryStatus status,
        String auditId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
