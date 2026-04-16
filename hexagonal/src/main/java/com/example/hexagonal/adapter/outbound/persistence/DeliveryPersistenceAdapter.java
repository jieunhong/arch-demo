package com.example.hexagonal.adapter.outbound.persistence;

import com.example.hexagonal.application.port.outbound.DeleteDeliveryPort;
import com.example.hexagonal.application.port.outbound.DeliveryStatisticsPort;
import com.example.hexagonal.application.port.outbound.LoadDeliveryPort;
import com.example.hexagonal.application.port.outbound.SaveDeliveryPort;
import com.example.hexagonal.domain.Delivery;
import com.example.hexagonal.domain.DeliveryStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

// 출력 어댑터: Delivery 관련 포트를 JPA로 구현.
// 통계 포트까지 여기에 몰아두었다. 더 커지면 StatisticsAdapter로 분리하면 된다 — Service에는 영향 없음.
@Component
@RequiredArgsConstructor
public class DeliveryPersistenceAdapter implements
        LoadDeliveryPort,
        SaveDeliveryPort,
        DeleteDeliveryPort,
        DeliveryStatisticsPort {

    private final DeliveryJpaRepository deliveryJpaRepository;

    @Override
    public Optional<Delivery> load(Long id) {
        return deliveryJpaRepository.findById(id).map(DeliveryJpaEntity::toDomain);
    }

    @Override
    public List<Delivery> loadAll() {
        return deliveryJpaRepository.findAll().stream().map(DeliveryJpaEntity::toDomain).toList();
    }

    @Override
    public Delivery save(Delivery delivery) {
        return deliveryJpaRepository.save(DeliveryJpaEntity.from(delivery)).toDomain();
    }

    @Override
    public void delete(Long id) {
        deliveryJpaRepository.deleteById(id);
    }

    @Override
    public long countByStatus(DeliveryStatus status) {
        return deliveryJpaRepository.countByStatus(status);
    }

    @Override
    public List<Delivery> findByRiderId(Long riderId) {
        return deliveryJpaRepository.findAllByRiderId(riderId).stream().map(DeliveryJpaEntity::toDomain).toList();
    }

    @Override
    public List<Delivery> findInPeriod(LocalDateTime from, LocalDateTime to) {
        return deliveryJpaRepository.findAllByCreatedAtBetween(from, to).stream()
                .map(DeliveryJpaEntity::toDomain)
                .toList();
    }
}
