package com.example.hexagonalextended.application.port.outbound;

import com.example.hexagonalextended.domain.Delivery;

import java.util.List;
import java.util.Optional;

// Outbound Port: 애플리케이션이 "밖에" 요구하는 계약.
// 영속성이든 외부 API든, 구현은 adapter가 책임진다.
public interface LoadDeliveryPort {
    Optional<Delivery> load(Long id);
    List<Delivery> loadAll();
}
