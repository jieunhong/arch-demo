package com.example.hexagonal.application.port.outbound;

// 고객 알림 포트. SMS/카카오 알림톡/푸시 — 무엇이든 어댑터가 책임진다.
public interface NotifyCustomerPort {
    void send(Long orderId, String message);
}
