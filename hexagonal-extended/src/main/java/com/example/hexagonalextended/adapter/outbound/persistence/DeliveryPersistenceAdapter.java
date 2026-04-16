package com.example.hexagonalextended.adapter.outbound.persistence;

import com.example.hexagonalextended.application.port.outbound.DeleteDeliveryPort;
import com.example.hexagonalextended.application.port.outbound.LoadDeliveryPort;
import com.example.hexagonalextended.application.port.outbound.SaveDeliveryPort;
import com.example.hexagonalextended.domain.Delivery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

// 출력 어댑터: 아웃바운드 포트를 JPA로 구현한다.
// 포트와 구현을 분리했기 때문에, 테스트에선 Fake로, 운영에선 JPA로 바꿔 끼울 수 있다.
@Component
@RequiredArgsConstructor
public class DeliveryPersistenceAdapter implements LoadDeliveryPort, SaveDeliveryPort, DeleteDeliveryPort {

    private final DeliveryJpaRepository deliveryJpaRepository;

    @Override
    public Optional<Delivery> load(Long id) {
        return deliveryJpaRepository.findById(id).map(DeliveryJpaEntity::toDomain);
    }

    @Override
    public List<Delivery> loadAll() {
        return deliveryJpaRepository.findAll().stream().map(DeliveryJpaEntity::toDomain).toList();
    }

    @Override
    public Delivery save(Delivery delivery) {
        return deliveryJpaRepository.save(DeliveryJpaEntity.from(delivery)).toDomain();
    }

    @Override
    public void delete(Long id) {
        deliveryJpaRepository.deleteById(id);
    }
}
