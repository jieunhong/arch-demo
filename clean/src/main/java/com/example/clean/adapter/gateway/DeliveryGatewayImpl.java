package com.example.clean.adapter.gateway;

import com.example.clean.entity.Delivery;
import com.example.clean.framework.persistence.DeliveryJpaEntity;
import com.example.clean.framework.persistence.DeliveryJpaRepository;
import com.example.clean.usecase.DeliveryGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

// Interface Adapter 계층: UseCase가 선언한 Gateway를 JPA로 구현.
// UseCase → Gateway(interface) ← GatewayImpl(JPA) : 의존성 화살표가 안쪽으로 향한다.
@Component
@RequiredArgsConstructor
public class DeliveryGatewayImpl implements DeliveryGateway {

    private final DeliveryJpaRepository deliveryJpaRepository;

    @Override
    public Delivery save(Delivery delivery) {
        return deliveryJpaRepository.save(DeliveryJpaEntity.from(delivery)).toDomain();
    }

    @Override
    public Optional<Delivery> findById(Long id) {
        return deliveryJpaRepository.findById(id).map(DeliveryJpaEntity::toDomain);
    }

    @Override
    public List<Delivery> findAll() {
        return deliveryJpaRepository.findAll().stream().map(DeliveryJpaEntity::toDomain).toList();
    }

    @Override
    public void deleteById(Long id) {
        deliveryJpaRepository.deleteById(id);
    }
}
