package com.example.layered.controller;

import com.example.layered.domain.DeliveryStatus;
import com.example.layered.dto.CancelDeliveryRequest;
import com.example.layered.dto.ChangeAddressRequest;
import com.example.layered.dto.ChangeStatusRequest;
import com.example.layered.dto.CreateDeliveryRequest;
import com.example.layered.dto.DeliveryResponse;
import com.example.layered.dto.ReassignRiderRequest;
import com.example.layered.service.DeliveryService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/deliveries")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryService deliveryService;

    @PostMapping
    public DeliveryResponse create(@RequestBody CreateDeliveryRequest request) {
        return DeliveryResponse.from(deliveryService.create(request));
    }

    @GetMapping("/{id}")
    public DeliveryResponse get(@PathVariable Long id) {
        return DeliveryResponse.from(deliveryService.get(id));
    }

    @GetMapping
    public List<DeliveryResponse> list() {
        return deliveryService.list().stream().map(DeliveryResponse::from).toList();
    }

    @PostMapping("/{id}/assign")
    public DeliveryResponse assignRider(@PathVariable Long id) {
        return DeliveryResponse.from(deliveryService.assignRider(id));
    }

    @PatchMapping("/{id}/status")
    public DeliveryResponse changeStatus(
            @PathVariable Long id,
            @RequestBody ChangeStatusRequest request
    ) {
        return DeliveryResponse.from(deliveryService.changeStatus(id, request));
    }

    @PostMapping("/{id}/cancel")
    public DeliveryResponse cancel(
            @PathVariable Long id,
            @RequestBody CancelDeliveryRequest request
    ) {
        return DeliveryResponse.from(deliveryService.cancel(id, request));
    }

    @PostMapping("/{id}/reassign")
    public DeliveryResponse reassign(
            @PathVariable Long id,
            @RequestBody ReassignRiderRequest request
    ) {
        return DeliveryResponse.from(deliveryService.reassignRider(id, request));
    }

    @PatchMapping("/{id}/address")
    public DeliveryResponse changeAddress(
            @PathVariable Long id,
            @RequestBody ChangeAddressRequest request
    ) {
        return DeliveryResponse.from(deliveryService.changeAddress(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deliveryService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/stats/by-status")
    public Map<DeliveryStatus, Long> countByStatus() {
        return deliveryService.countByStatus();
    }

    @GetMapping("/stats/by-rider/{riderId}")
    public List<DeliveryResponse> listByRider(@PathVariable Long riderId) {
        return deliveryService.listByRider(riderId).stream().map(DeliveryResponse::from).toList();
    }

    @GetMapping("/stats/period")
    public List<DeliveryResponse> listInPeriod(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to
    ) {
        return deliveryService.listInPeriod(from, to).stream().map(DeliveryResponse::from).toList();
    }
}