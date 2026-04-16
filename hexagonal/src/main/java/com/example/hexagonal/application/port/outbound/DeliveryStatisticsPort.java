package com.example.hexagonal.application.port.outbound;

import com.example.hexagonal.domain.Delivery;
import com.example.hexagonal.domain.DeliveryStatus;

import java.time.LocalDateTime;
import java.util.List;

public interface DeliveryStatisticsPort {
    long countByStatus(DeliveryStatus status);
    List<Delivery> findByRiderId(Long riderId);
    List<Delivery> findInPeriod(LocalDateTime from, LocalDateTime to);
}
