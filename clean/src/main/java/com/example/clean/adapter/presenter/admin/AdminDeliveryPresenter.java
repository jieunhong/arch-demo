package com.example.clean.adapter.presenter.admin;

import com.example.clean.usecase.DeliveryResponseModel;
import com.example.clean.usecase.get.ChannelGetDeliveryOutputBoundary;
import lombok.Getter;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

// 관리자용 Presenter.
// 감사 로그 ID 생성 규칙은 여기에만 있다.
// 고객/라이더 Presenter는 이 파일을 볼 일이 없고, 반대도 마찬가지다.
@Component
@RequestScope
@Getter
public class AdminDeliveryPresenter implements ChannelGetDeliveryOutputBoundary {

    private AdminDeliveryViewModel viewModel;
    private Long notFoundId;

    @Override
    public void present(DeliveryResponseModel r) {
        this.viewModel = new AdminDeliveryViewModel(
                r.id(),
                r.orderId(),
                r.riderId(),
                r.address(),
                r.status(),
                "AUDIT-" + r.id(),
                r.createdAt(),
                r.updatedAt()
        );
    }

    @Override
    public void notFound(Long id) {
        this.notFoundId = id;
    }
}
