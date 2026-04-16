package com.example.hexagonal.application.port.inbound;

import com.example.hexagonal.domain.Delivery;
import com.example.hexagonal.domain.DeliveryStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

// 조회/통계는 별도 유스케이스로 뺀다 — 쓰기 유스케이스와 의존성이 섞이지 않게.
public interface DeliveryStatisticsUseCase {
    Map<DeliveryStatus, Long> countByStatus();
    List<Delivery> listByRider(Long riderId);
    List<Delivery> listInPeriod(LocalDateTime from, LocalDateTime to);
}
