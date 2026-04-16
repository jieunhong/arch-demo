package com.example.clean.framework.web;

import com.example.clean.adapter.controller.AdminDeliveryController;
import com.example.clean.adapter.presenter.admin.AdminDeliveryViewModel;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/api/deliveries")
@RequiredArgsConstructor
public class AdminDeliveryRestController {

    private final AdminDeliveryController controller;

    @GetMapping("/{id}")
    public AdminDeliveryViewModel get(@PathVariable Long id) {
        return controller.get(id);
    }
}
