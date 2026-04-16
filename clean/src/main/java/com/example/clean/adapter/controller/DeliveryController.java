package com.example.clean.adapter.controller;

import com.example.clean.adapter.presenter.DeliveryPresenter;
import com.example.clean.adapter.presenter.DeliveryViewModel;
import com.example.clean.entity.DeliveryStatus;
import com.example.clean.usecase.changestatus.ChangeDeliveryStatusRequestModel;
import com.example.clean.usecase.changestatus.ChangeDeliveryStatusUseCase;
import com.example.clean.usecase.create.CreateDeliveryRequestModel;
import com.example.clean.usecase.create.CreateDeliveryUseCase;
import com.example.clean.usecase.delete.DeleteDeliveryUseCase;
import com.example.clean.usecase.get.GetDeliveryUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.NoSuchElementException;

// Interface Adapter 계층의 Controller.
// Spring에 묶이지 않은 "순수" Controller — framework/web 에서 HTTP로 감싼다.
// UseCase(Input Boundary)만 의존. Presenter에서 ViewModel을 꺼내 반환.
@Component
@RequiredArgsConstructor
public class DeliveryController {

    private final CreateDeliveryUseCase createDeliveryUseCase;
    private final GetDeliveryUseCase getDeliveryUseCase;
    private final ChangeDeliveryStatusUseCase changeDeliveryStatusUseCase;
    private final DeleteDeliveryUseCase deleteDeliveryUseCase;
    private final DeliveryPresenter presenter;

    public DeliveryViewModel create(Long orderId, String address) {
        createDeliveryUseCase.execute(new CreateDeliveryRequestModel(orderId, address));
        return presenter.getViewModel();
    }

    public DeliveryViewModel get(Long id) {
        getDeliveryUseCase.getOne(id);
        DeliveryViewModel viewModel = presenter.getViewModel();
        if (viewModel == null) {
            throw new NoSuchElementException("Delivery not found: " + presenter.getNotFoundId());
        }
        return viewModel;
    }

    public List<DeliveryViewModel> list() {
        getDeliveryUseCase.getAll();
        return presenter.getViewModels();
    }

    public DeliveryViewModel changeStatus(Long id, DeliveryStatus status, Long riderId) {
        changeDeliveryStatusUseCase.execute(new ChangeDeliveryStatusRequestModel(id, status, riderId));
        DeliveryViewModel viewModel = presenter.getViewModel();
        if (viewModel == null) {
            throw new NoSuchElementException("Delivery not found: " + presenter.getNotFoundId());
        }
        return viewModel;
    }

    public void delete(Long id) {
        deleteDeliveryUseCase.execute(id);
    }
}
