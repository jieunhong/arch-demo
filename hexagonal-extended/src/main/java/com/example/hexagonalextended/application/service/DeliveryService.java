package com.example.hexagonalextended.application.service;

import com.example.hexagonalextended.application.port.inbound.ChangeDeliveryStatusCommand;
import com.example.hexagonalextended.application.port.inbound.ChangeDeliveryStatusUseCase;
import com.example.hexagonalextended.application.port.inbound.CreateDeliveryCommand;
import com.example.hexagonalextended.application.port.inbound.CreateDeliveryUseCase;
import com.example.hexagonalextended.application.port.inbound.DeleteDeliveryUseCase;
import com.example.hexagonalextended.application.port.inbound.GetDeliveryUseCase;
import com.example.hexagonalextended.application.port.outbound.DeleteDeliveryPort;
import com.example.hexagonalextended.application.port.outbound.LoadDeliveryPort;
import com.example.hexagonalextended.application.port.outbound.SaveDeliveryPort;
import com.example.hexagonalextended.domain.Delivery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// 유스케이스 인터페이스를 구현하고, 아웃바운드 포트만 알고 있다.
// JPA도 HTTP도 모른다. 포트 뒤에 무엇이 있는지 모른 채 도메인 규칙만 다룬다.
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class DeliveryService implements
        CreateDeliveryUseCase,
        GetDeliveryUseCase,
        ChangeDeliveryStatusUseCase,
        DeleteDeliveryUseCase {

    private final LoadDeliveryPort loadDeliveryPort;
    private final SaveDeliveryPort saveDeliveryPort;
    private final DeleteDeliveryPort deleteDeliveryPort;

    @Override
    @Transactional
    public Delivery create(CreateDeliveryCommand command) {
        return saveDeliveryPort.save(Delivery.create(command.orderId(), command.address()));
    }

    @Override
    public Delivery get(Long id) {
        return loadDeliveryPort.load(id)
                .orElseThrow(() -> new IllegalArgumentException("Delivery not found: " + id));
    }

    @Override
    public List<Delivery> list() {
        return loadDeliveryPort.loadAll();
    }

    @Override
    @Transactional
    public Delivery changeStatus(ChangeDeliveryStatusCommand command) {
        Delivery current = get(command.id());
        Delivery updated = current.changeStatus(command.status(), command.riderId());
        return saveDeliveryPort.save(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        deleteDeliveryPort.delete(id);
    }
}
