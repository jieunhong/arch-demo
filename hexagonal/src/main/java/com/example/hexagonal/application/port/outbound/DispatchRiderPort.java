package com.example.hexagonal.application.port.outbound;

// 외부 배차 시스템과의 계약.
// 어떤 프로토콜(REST/gRPC/Kafka)로 붙든 어댑터 쪽 사정이다.
public interface DispatchRiderPort {
    Long requestNearestRider(String address);
    void notifyReassignment(Long oldRiderId, Long newRiderId, Long deliveryId);
}
