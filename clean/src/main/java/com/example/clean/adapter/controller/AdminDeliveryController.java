package com.example.clean.adapter.controller;

import com.example.clean.adapter.presenter.admin.AdminDeliveryPresenter;
import com.example.clean.adapter.presenter.admin.AdminDeliveryViewModel;
import com.example.clean.usecase.get.GetDeliveryByChannelUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
@RequiredArgsConstructor
public class AdminDeliveryController {

    private final GetDeliveryByChannelUseCase getDeliveryByChannelUseCase;
    private final AdminDeliveryPresenter presenter;

    public AdminDeliveryViewModel get(Long id) {
        getDeliveryByChannelUseCase.execute(id, presenter);
        AdminDeliveryViewModel viewModel = presenter.getViewModel();
        if (viewModel == null) {
            throw new NoSuchElementException("Delivery not found: " + presenter.getNotFoundId());
        }
        return viewModel;
    }
}
