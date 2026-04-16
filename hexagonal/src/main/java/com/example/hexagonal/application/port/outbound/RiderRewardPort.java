package com.example.hexagonal.application.port.outbound;

import java.math.BigDecimal;

public interface RiderRewardPort {
    void earn(Long riderId, BigDecimal amount);
    void revoke(Long riderId, BigDecimal amount, String reason);
}
