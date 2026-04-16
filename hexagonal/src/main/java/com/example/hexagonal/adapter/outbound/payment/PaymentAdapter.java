package com.example.hexagonal.adapter.outbound.payment;

import com.example.hexagonal.application.port.outbound.PaymentPort;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class PaymentAdapter implements PaymentPort {

    @Override
    public void confirm(Long orderId, BigDecimal amount) {
        System.out.println("[Payment] orderId=" + orderId + " 결제 확정 amount=" + amount);
    }

    @Override
    public void refund(Long orderId, BigDecimal amount, String reason) {
        System.out.println("[Payment] orderId=" + orderId + " 환불 amount=" + amount + " reason=" + reason);
    }
}
