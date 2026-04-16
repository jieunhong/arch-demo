package com.example.hexagonal.adapter.outbound.persistence;

import com.example.hexagonal.domain.Delivery;
import com.example.hexagonal.domain.DeliveryStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// JPA 엔티티. 도메인 모델과 분리되어 있다.
// 도메인에 필드가 추가되면 이 클래스와 매핑만 같이 손대면 된다.
// 응답 DTO나 WebRequest는 영향받지 않는다 (어댑터 경계에서 멈추므로).
@Entity
@Table(name = "delivery")
public class DeliveryJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long orderId;

    @Column
    private Long riderId;

    @Column(nullable = false)
    private String address;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DeliveryStatus status;

    @Column(nullable = false)
    private BigDecimal deliveryFee;

    @Column
    private String cancelReason;

    @Column
    private LocalDateTime estimatedArrivalAt;

    @Column
    private LocalDateTime pickedUpAt;

    @Column
    private LocalDateTime deliveredAt;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    protected DeliveryJpaEntity() {
    }

    private DeliveryJpaEntity(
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
        this.id = id;
        this.orderId = orderId;
        this.riderId = riderId;
        this.address = address;
        this.status = status;
        this.deliveryFee = deliveryFee;
        this.cancelReason = cancelReason;
        this.estimatedArrivalAt = estimatedArrivalAt;
        this.pickedUpAt = pickedUpAt;
        this.deliveredAt = deliveredAt;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static DeliveryJpaEntity from(Delivery delivery) {
        return new DeliveryJpaEntity(
                delivery.id(),
                delivery.orderId(),
                delivery.riderId(),
                delivery.address(),
                delivery.status(),
                delivery.deliveryFee(),
                delivery.cancelReason(),
                delivery.estimatedArrivalAt(),
                delivery.pickedUpAt(),
                delivery.deliveredAt(),
                delivery.createdAt(),
                delivery.updatedAt()
        );
    }

    public Delivery toDomain() {
        return new Delivery(
                id, orderId, riderId, address, status,
                deliveryFee, cancelReason, estimatedArrivalAt, pickedUpAt, deliveredAt,
                createdAt, updatedAt
        );
    }
}
