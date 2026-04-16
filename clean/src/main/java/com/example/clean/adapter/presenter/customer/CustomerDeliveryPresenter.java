package com.example.clean.adapter.presenter.customer;

import com.example.clean.usecase.DeliveryResponseModel;
import com.example.clean.usecase.get.ChannelGetDeliveryOutputBoundary;
import lombok.Getter;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

// 고객용 Presenter.
// 마스킹 규칙은 여기에만 있다 — 다른 Presenter는 이 파일을 건드릴 일이 없다.
// 규칙이 바뀌면 이 한 곳만 수정하면 끝이고, UseCase/Interactor/도메인/다른 채널 모두 무관.
@Component
@RequestScope
@Getter
public class CustomerDeliveryPresenter implements ChannelGetDeliveryOutputBoundary {

    private CustomerDeliveryViewModel viewModel;
    private Long notFoundId;

    @Override
    public void present(DeliveryResponseModel r) {
        this.viewModel = new CustomerDeliveryViewModel(
                r.id(),
                r.orderId(),
                maskRiderId(r.riderId()),
                r.address(),
                r.status() == null ? null : r.status().name(),
                r.createdAt(),
                r.updatedAt()
        );
    }

    @Override
    public void notFound(Long id) {
        this.notFoundId = id;
    }

    private static String maskRiderId(Long riderId) {
        if (riderId == null) {
            return null;
        }
        String raw = String.valueOf(riderId);
        if (raw.length() <= 2) {
            return "r***" + raw;
        }
        return "r***" + raw.substring(raw.length() - 2);
    }
}
