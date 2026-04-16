package com.example.hexagonal.application.port.outbound;

import java.math.BigDecimal;

public interface PaymentPort {
    void confirm(Long orderId, BigDecimal amount);
    void refund(Long orderId, BigDecimal amount, String reason);
}
