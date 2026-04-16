package com.example.clean.framework.web;

import com.example.clean.adapter.controller.CustomerDeliveryController;
import com.example.clean.adapter.presenter.customer.CustomerDeliveryViewModel;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customer/api/deliveries")
@RequiredArgsConstructor
public class CustomerDeliveryRestController {

    private final CustomerDeliveryController controller;

    @GetMapping("/{id}")
    public CustomerDeliveryViewModel get(@PathVariable Long id) {
        return controller.get(id);
    }
}
