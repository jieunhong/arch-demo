package com.example.clean.usecase;

import com.example.clean.entity.Delivery;

import java.util.List;
import java.util.Optional;

// Gateway (= 클린에서의 영속성 추상화).
// UseCase 계층이 선언하고, 바깥 계층(adapter.gateway)이 구현한다 — 의존성 역전.
public interface DeliveryGateway {
    Delivery save(Delivery delivery);
    Optional<Delivery> findById(Long id);
    List<Delivery> findAll();
    void deleteById(Long id);
}
