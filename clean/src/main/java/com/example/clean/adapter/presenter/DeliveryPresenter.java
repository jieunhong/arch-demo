package com.example.clean.adapter.presenter;

import com.example.clean.usecase.DeliveryResponseModel;
import com.example.clean.usecase.changestatus.ChangeDeliveryStatusOutputBoundary;
import com.example.clean.usecase.create.CreateDeliveryOutputBoundary;
import com.example.clean.usecase.get.GetDeliveryOutputBoundary;
import lombok.Getter;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import java.util.Collections;
import java.util.List;

// Presenter: UseCase의 Output Boundary를 구현하고, ResponseModel → ViewModel로 변환해 보관.
// 요청 스코프로 두어 Controller가 UseCase 실행 후 ViewModel을 꺼내 응답한다.
// UseCase는 HTTP를 모른 채 present만 호출하면 끝 — 의존성 방향이 항상 안쪽으로.
@Component
@RequestScope
@Getter
public class DeliveryPresenter implements
        CreateDeliveryOutputBoundary,
        GetDeliveryOutputBoundary,
        ChangeDeliveryStatusOutputBoundary {

    private DeliveryViewModel viewModel;
    private List<DeliveryViewModel> viewModels = Collections.emptyList();
    private Long notFoundId;

    @Override
    public void present(DeliveryResponseModel response) {
        this.viewModel = toViewModel(response);
    }

    @Override
    public void presentOne(DeliveryResponseModel response) {
        this.viewModel = toViewModel(response);
    }

    @Override
    public void presentAll(List<DeliveryResponseModel> responses) {
        this.viewModels = responses.stream().map(this::toViewModel).toList();
    }

    @Override
    public void notFound(Long id) {
        this.notFoundId = id;
    }

    private DeliveryViewModel toViewModel(DeliveryResponseModel r) {
        return new DeliveryViewModel(
                r.id(), r.orderId(), r.riderId(), r.address(), r.status(), r.createdAt(), r.updatedAt()
        );
    }
}
