package com.example.layered.domain;

// 상태가 늘어날 때마다 Service의 changeStatus if-else 와 외부 연동 호출 분기도 같이 부푼다.
public enum DeliveryStatus {
    PENDING,
    ASSIGNED,
    PICKED_UP,
    DELIVERED,
    FAILED,
    CANCELLED,
    REFUNDED
}