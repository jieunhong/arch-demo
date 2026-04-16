package com.example.clean.framework.web;

import com.example.clean.adapter.controller.DeliveryController;
import com.example.clean.adapter.presenter.DeliveryViewModel;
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

// Frameworks & Drivers 계층의 REST 엔드포인트.
// Spring 어노테이션이 붙는 "진짜" HTTP 면.
// 실제 일은 안쪽 Controller에 위임하고, 자신은 HTTP 변환만 맡는다.
@RestController
@RequestMapping("/deliveries")
@RequiredArgsConstructor
public class DeliveryRestController {

    private final DeliveryController deliveryController;

    @PostMapping
    public DeliveryViewModel create(@RequestBody CreateDeliveryHttpRequest request) {
        return deliveryController.create(request.orderId(), request.address());
    }

    @GetMapping("/{id}")
    public DeliveryViewModel get(@PathVariable Long id) {
        return deliveryController.get(id);
    }

    @GetMapping
    public List<DeliveryViewModel> list() {
        return deliveryController.list();
    }

    @PatchMapping("/{id}/status")
    public DeliveryViewModel changeStatus(
            @PathVariable Long id,
            @RequestBody ChangeStatusHttpRequest request
    ) {
        return deliveryController.changeStatus(id, request.status(), request.riderId());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deliveryController.delete(id);
        return ResponseEntity.noContent().build();
    }
}
