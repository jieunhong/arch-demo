package com.example.clean.framework.persistence;

import com.example.clean.entity.Delivery;
import com.example.clean.entity.DeliveryStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

// Frameworks & Drivers 계층 - 가장 바깥쪽.
// JPA 매핑 전용 객체. Entity(도메인)와는 별개.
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
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        this.id = id;
        this.orderId = orderId;
        this.riderId = riderId;
        this.address = address;
        this.status = status;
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
                delivery.createdAt(),
                delivery.updatedAt()
        );
    }

    public Delivery toDomain() {
        return new Delivery(id, orderId, riderId, address, status, createdAt, updatedAt);
    }
}
