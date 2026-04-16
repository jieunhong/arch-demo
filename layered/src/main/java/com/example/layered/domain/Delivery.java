package com.example.layered.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// 계층 아키텍처의 전형: 도메인 = JPA 엔티티.
// 같은 클래스가 DB 매핑도 하고, 서비스 로직도 실어나르고, 필요하면 컨트롤러 응답에도 노출된다.
// 필드가 늘어날수록 Response DTO, Repository 쿼리, Service 분기까지 줄줄이 같이 고쳐야 한다.
@Entity
@Table(name = "delivery")
@Getter
public class Delivery {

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

    protected Delivery() {
    }

    public Delivery(Long orderId, String address, BigDecimal deliveryFee, LocalDateTime estimatedArrivalAt) {
        LocalDateTime now = LocalDateTime.now();
        this.orderId = orderId;
        this.address = address;
        this.deliveryFee = deliveryFee;
        this.estimatedArrivalAt = estimatedArrivalAt;
        this.status = DeliveryStatus.PENDING;
        this.createdAt = now;
        this.updatedAt = now;
    }

    // 전이 유효성은 Service의 changeStatus에서도 체크하고, 여기서도 일부 체크한다.
    // "도메인이 상태를 스스로 지키는가"와 "서비스가 규칙을 조립하는가"가 섞여서 책임 경계가 모호해진다.
    public void changeStatus(DeliveryStatus next) {
        this.status = next;
        this.updatedAt = LocalDateTime.now();
    }

    public void assignRider(Long riderId) {
        this.riderId = riderId;
        this.status = DeliveryStatus.ASSIGNED;
        this.updatedAt = LocalDateTime.now();
    }

    public void markPickedUp() {
        this.status = DeliveryStatus.PICKED_UP;
        this.pickedUpAt = LocalDateTime.now();
        this.updatedAt = this.pickedUpAt;
    }

    public void markDelivered() {
        this.status = DeliveryStatus.DELIVERED;
        this.deliveredAt = LocalDateTime.now();
        this.updatedAt = this.deliveredAt;
    }

    public void markFailed(String reason) {
        this.status = DeliveryStatus.FAILED;
        this.cancelReason = reason;
        this.updatedAt = LocalDateTime.now();
    }

    public void markCancelled(String reason) {
        this.status = DeliveryStatus.CANCELLED;
        this.cancelReason = reason;
        this.updatedAt = LocalDateTime.now();
    }

    public void markRefunded() {
        this.status = DeliveryStatus.REFUNDED;
        this.updatedAt = LocalDateTime.now();
    }

    public void changeAddress(String address) {
        this.address = address;
        this.updatedAt = LocalDateTime.now();
    }
}