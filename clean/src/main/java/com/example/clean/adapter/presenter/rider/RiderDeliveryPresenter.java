package com.example.clean.adapter.presenter.rider;

import com.example.clean.entity.DeliveryStatus;
import com.example.clean.usecase.DeliveryResponseModel;
import com.example.clean.usecase.get.ChannelGetDeliveryOutputBoundary;
import lombok.Getter;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

// 라이더용 Presenter.
// 한국어 상태 라벨, 도로명 파싱, 해시 식별자 — 이 세 규칙이 모두 이 클래스 안에 있다.
// 라이더용 문구가 바뀔 때도 이 한 곳만 보면 된다.
@Component
@RequestScope
@Getter
public class RiderDeliveryPresenter implements ChannelGetDeliveryOutputBoundary {

    private RiderDeliveryViewModel viewModel;
    private Long notFoundId;

    @Override
    public void present(DeliveryResponseModel r) {
        this.viewModel = new RiderDeliveryViewModel(
                r.id(),
                toOrderRef(r.orderId()),
                toRoadAddress(r.address()),
                toKoreanLabel(r.status())
        );
    }

    @Override
    public void notFound(Long id) {
        this.notFoundId = id;
    }

    private static String toKoreanLabel(DeliveryStatus status) {
        if (status == null) {
            return null;
        }
        return switch (status) {
            case PENDING -> "배차 대기";
            case PICKED_UP -> "배달 중";
            case DELIVERED -> "배달 완료";
            case CANCELLED -> "취소됨";
        };
    }

    private static String toRoadAddress(String address) {
        if (address == null || address.isBlank()) {
            return address;
        }
        String[] tokens = address.trim().split("\\s+");
        if (tokens.length <= 2) {
            return address;
        }
        return tokens[tokens.length - 2] + " " + tokens[tokens.length - 1];
    }

    private static String toOrderRef(Long orderId) {
        if (orderId == null) {
            return null;
        }
        return "ord-" + Integer.toHexString(orderId.hashCode()).toUpperCase();
    }
}
