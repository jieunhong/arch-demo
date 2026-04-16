package com.example.clean.usecase.get;

import com.example.clean.usecase.DeliveryResponseModel;

// 채널별 Presenter가 구현하는 경량 Output Boundary.
// 기존 GetDeliveryOutputBoundary 는 단건/전체 조회 + notFound 세 메서드를 갖지만,
// 채널별 상세 조회는 단건 + notFound 만 필요하므로 별도 인터페이스로 분리했다.
// 덕분에 채널별 Presenter 가 기존 GetDeliveryOutputBoundary 와 빈 충돌을 일으키지 않는다.
public interface ChannelGetDeliveryOutputBoundary {
    void present(DeliveryResponseModel response);
    void notFound(Long id);
}
