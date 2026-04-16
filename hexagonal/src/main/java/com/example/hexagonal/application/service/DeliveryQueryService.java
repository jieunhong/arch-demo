package com.example.hexagonal.application.service;

import com.example.hexagonal.application.port.inbound.DeliveryStatisticsUseCase;
import com.example.hexagonal.application.port.inbound.GetDeliveryUseCase;
import com.example.hexagonal.application.port.outbound.DeliveryStatisticsPort;
import com.example.hexagonal.application.port.outbound.LoadDeliveryPort;
import com.example.hexagonal.domain.Delivery;
import com.example.hexagonal.domain.DeliveryStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

// 조회 전용 Service. Command 쪽과 의존성이 섞이지 않는다.
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class DeliveryQueryService implements GetDeliveryUseCase, DeliveryStatisticsUseCase {

    private final LoadDeliveryPort loadDeliveryPort;
    private final DeliveryStatisticsPort deliveryStatisticsPort;

    @Override
    public Delivery get(Long id) {
        return loadDeliveryPort.load(id)
                .orElseThrow(() -> new IllegalArgumentException("Delivery not found: " + id));
    }

    @Override
    public List<Delivery> list() {
        return loadDeliveryPort.loadAll();
    }

    @Override
    public Map<DeliveryStatus, Long> countByStatus() {
        Map<DeliveryStatus, Long> result = new EnumMap<>(DeliveryStatus.class);
        for (DeliveryStatus status : DeliveryStatus.values()) {
            result.put(status, deliveryStatisticsPort.countByStatus(status));
        }
        return result;
    }

    @Override
    public List<Delivery> listByRider(Long riderId) {
        return deliveryStatisticsPort.findByRiderId(riderId);
    }

    @Override
    public List<Delivery> listInPeriod(LocalDateTime from, LocalDateTime to) {
        return deliveryStatisticsPort.findInPeriod(from, to);
    }
}
