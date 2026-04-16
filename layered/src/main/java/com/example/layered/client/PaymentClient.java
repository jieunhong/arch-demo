package com.example.layered.client;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

// 결제 확정/환불 호출. 외부 PG 의존.
// Service 내부에 이 호출이 박혀 있으면 @Transactional 경계 안에서 외부 I/O가 일어나는 구조가 된다.
// DB 커밋 전 PG 실패, PG 성공 후 DB 롤백 같은 정합성 문제를 Service가 직접 떠안게 된다.
@Component
public class PaymentClient {

    public void confirm(Long orderId, BigDecimal amount) {
        System.out.println("[Payment] orderId=" + orderId + " 결제 확정 amount=" + amount);
    }

    public void refund(Long orderId, BigDecimal amount, String reason) {
        System.out.println("[Payment] orderId=" + orderId + " 환불 amount=" + amount + " reason=" + reason);
    }
}