package com.example.clean.adapter.controller;

import com.example.clean.adapter.presenter.customer.CustomerDeliveryPresenter;
import com.example.clean.adapter.presenter.customer.CustomerDeliveryViewModel;
import com.example.clean.usecase.get.GetDeliveryByChannelUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

// Interface Adapter 계층의 고객 채널 Controller.
// UseCase는 공용 GetDeliveryByChannelUseCase 하나, Presenter만 고객 전용을 주입받는다.
@Component
@RequiredArgsConstructor
public class CustomerDeliveryController {

    private final GetDeliveryByChannelUseCase getDeliveryByChannelUseCase;
    private final CustomerDeliveryPresenter presenter;

    public CustomerDeliveryViewModel get(Long id) {
        getDeliveryByChannelUseCase.execute(id, presenter);
        CustomerDeliveryViewModel viewModel = presenter.getViewModel();
        if (viewModel == null) {
            throw new NoSuchElementException("Delivery not found: " + presenter.getNotFoundId());
        }
        return viewModel;
    }
}
