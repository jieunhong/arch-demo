package com.example.clean.adapter.presenter.customer;

import java.time.LocalDateTime;

// 고객 앱이 직접 받는 모양. riderId는 이미 마스킹되어 있다.
public record CustomerDeliveryViewModel(
        Long id,
        Long orderId,
        String riderIdMasked,
        String address,
        String status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
