package com.example.hexagonalextended.adapter.inbound.web;

import com.example.hexagonalextended.domain.Delivery;
import com.example.hexagonalextended.domain.DeliveryStatus;
import org.springframework.stereotype.Component;

// 라이더용 매핑만 모아둔 컴포넌트.
// 다른 채널(고객/관리자)은 각자 자기 방식으로 매핑한다.
@Component
public class RiderDeliveryViewMapper {

    public RiderDeliveryResponse toResponse(Delivery delivery) {
        return new RiderDeliveryResponse(
                delivery.id(),
                toOrderRef(delivery.orderId()),
                toRoadAddress(delivery.address()),
                toKoreanLabel(delivery.status())
        );
    }

    // [PAIN POINT 4] 상태 한국어 번역이 라이더용 매퍼 안에만 있습니다.
    // "고객용에서도 한국어로 보여달라"는 요구가 오면 이 로직을 어디로 옮겨야 할까요?
    // 도메인(DeliveryStatus)에 넣자니 도메인이 "표현 언어"를 알게 되고,
    // 공통 util로 빼자니 채널마다 용어가 조금씩 다릅니다
    // (예: 고객은 "배달 중" 대신 "라이더 이동 중" 을 원할 수도 있음).
    private String toKoreanLabel(DeliveryStatus status) {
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

    // 주소 마지막 토큰 두 개(도로명 + 번지)만 노출.
    // "서울시 강남구 테헤란로 123" -> "테헤란로 123"
    private String toRoadAddress(String address) {
        if (address == null || address.isBlank()) {
            return address;
        }
        String[] tokens = address.trim().split("\\s+");
        if (tokens.length <= 2) {
            return address;
        }
        return tokens[tokens.length - 2] + " " + tokens[tokens.length - 1];
    }

    // orderId 원본 대신 짧은 해시 식별자. 라이더가 민감한 주문 번호 자체는 볼 필요 없다.
    private String toOrderRef(Long orderId) {
        if (orderId == null) {
            return null;
        }
        return "ord-" + Integer.toHexString(orderId.hashCode()).toUpperCase();
    }
}
