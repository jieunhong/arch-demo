package com.example.hexagonal.adapter.outbound.reward;

import com.example.hexagonal.application.port.outbound.RiderRewardPort;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class RiderRewardAdapter implements RiderRewardPort {

    @Override
    public void earn(Long riderId, BigDecimal amount) {
        System.out.println("[Point] riderId=" + riderId + " 적립 amount=" + amount);
    }

    @Override
    public void revoke(Long riderId, BigDecimal amount, String reason) {
        System.out.println("[Point] riderId=" + riderId + " 차감 amount=" + amount + " reason=" + reason);
    }
}
