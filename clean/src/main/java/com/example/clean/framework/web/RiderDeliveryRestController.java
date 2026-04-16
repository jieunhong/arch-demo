package com.example.clean.framework.web;

import com.example.clean.adapter.controller.RiderDeliveryController;
import com.example.clean.adapter.presenter.rider.RiderDeliveryViewModel;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rider/api/deliveries")
@RequiredArgsConstructor
public class RiderDeliveryRestController {

    private final RiderDeliveryController controller;

    @GetMapping("/{id}")
    public RiderDeliveryViewModel get(@PathVariable Long id) {
        return controller.get(id);
    }
}
