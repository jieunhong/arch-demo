package com.example.layered.repository;

import com.example.layered.domain.Delivery;
import com.example.layered.domain.DeliveryStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

// 레포지토리는 Spring Data JPA 인터페이스 그대로 노출.
// 통계/조회 요구사항이 늘어날수록 메서드가 줄줄이 붙는다.
// Service가 이걸 직접 주입받아 쓰기 때문에, 쿼리를 최적화하거나 다른 저장소로 분리하려면
// Service 코드 여러 군데를 같이 건드려야 한다.
public interface DeliveryRepository extends JpaRepository<Delivery, Long> {

    List<Delivery> findAllByStatus(DeliveryStatus status);

    List<Delivery> findAllByRiderId(Long riderId);

    long countByStatus(DeliveryStatus status);

    long countByRiderIdAndStatus(Long riderId, DeliveryStatus status);

    List<Delivery> findAllByCreatedAtBetween(LocalDateTime from, LocalDateTime to);
}