package com.example.hexagonal.adapter.outbound.persistence;

import com.example.hexagonal.domain.DeliveryStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface DeliveryJpaRepository extends JpaRepository<DeliveryJpaEntity, Long> {
    long countByStatus(DeliveryStatus status);
    List<DeliveryJpaEntity> findAllByRiderId(Long riderId);
    List<DeliveryJpaEntity> findAllByCreatedAtBetween(LocalDateTime from, LocalDateTime to);
}
