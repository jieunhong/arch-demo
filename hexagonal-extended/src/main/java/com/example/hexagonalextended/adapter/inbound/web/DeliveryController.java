package com.example.hexagonalextended.adapter.inbound.web;

import com.example.hexagonalextended.application.port.inbound.ChangeDeliveryStatusCommand;
import com.example.hexagonalextended.application.port.inbound.ChangeDeliveryStatusUseCase;
import com.example.hexagonalextended.application.port.inbound.CreateDeliveryCommand;
import com.example.hexagonalextended.application.port.inbound.CreateDeliveryUseCase;
import com.example.hexagonalextended.application.port.inbound.DeleteDeliveryUseCase;
import com.example.hexagonalextended.application.port.inbound.GetDeliveryUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// 고객 앱 입력 어댑터.
// 매핑은 CustomerDeliveryResponse.from 에 들어 있고, 이 컨트롤러는 그걸 호출만 한다.
@RestController
@RequestMapping("/customer/api/deliveries")
@RequiredArgsConstructor
public class DeliveryController {

    private final CreateDeliveryUseCase createDeliveryUseCase;
    private final GetDeliveryUseCase getDeliveryUseCase;
    private final ChangeDeliveryStatusUseCase changeDeliveryStatusUseCase;
    private final DeleteDeliveryUseCase deleteDeliveryUseCase;

    @PostMapping
    public CustomerDeliveryResponse create(@RequestBody CreateDeliveryWebRequest request) {
        return CustomerDeliveryResponse.from(
                createDeliveryUseCase.create(new CreateDeliveryCommand(request.orderId(), request.address()))
        );
    }

    @GetMapping("/{id}")
    public CustomerDeliveryResponse get(@PathVariable Long id) {
        return CustomerDeliveryResponse.from(getDeliveryUseCase.get(id));
    }

    @GetMapping
    public List<CustomerDeliveryResponse> list() {
        return getDeliveryUseCase.list().stream().map(CustomerDeliveryResponse::from).toList();
    }

    @PatchMapping("/{id}/status")
    public CustomerDeliveryResponse changeStatus(
            @PathVariable Long id,
            @RequestBody ChangeStatusWebRequest request
    ) {
        return CustomerDeliveryResponse.from(
                changeDeliveryStatusUseCase.changeStatus(
                        new ChangeDeliveryStatusCommand(id, request.status(), request.riderId())
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deleteDeliveryUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
