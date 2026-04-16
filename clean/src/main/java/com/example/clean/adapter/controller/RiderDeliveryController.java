package com.example.clean.adapter.controller;

import com.example.clean.adapter.presenter.rider.RiderDeliveryPresenter;
import com.example.clean.adapter.presenter.rider.RiderDeliveryViewModel;
import com.example.clean.usecase.get.GetDeliveryByChannelUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
@RequiredArgsConstructor
public class RiderDeliveryController {

    private final GetDeliveryByChannelUseCase getDeliveryByChannelUseCase;
    private final RiderDeliveryPresenter presenter;

    public RiderDeliveryViewModel get(Long id) {
        getDeliveryByChannelUseCase.execute(id, presenter);
        RiderDeliveryViewModel viewModel = presenter.getViewModel();
        if (viewModel == null) {
            throw new NoSuchElementException("Delivery not found: " + presenter.getNotFoundId());
        }
        return viewModel;
    }
}
