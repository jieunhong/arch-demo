package com.example.layered.client;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

// 라이더 정산 포인트 지급. 포인트 정책이 바뀌면 Service 내부 호출부를 찾아 고쳐야 한다.
@Component
public class PointClient {

    public void earn(Long riderId, BigDecimal amount) {
        System.out.println("[Point] riderId=" + riderId + " 적립 amount=" + amount);
    }

    public void revoke(Long riderId, BigDecimal amount, String reason) {
        System.out.println("[Point] riderId=" + riderId + " 차감 amount=" + amount + " reason=" + reason);
    }
}