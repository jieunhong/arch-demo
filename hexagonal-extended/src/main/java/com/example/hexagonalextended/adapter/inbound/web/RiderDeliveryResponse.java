package com.example.hexagonalextended.adapter.inbound.web;

// 라이더 앱용 응답 DTO.
// - 상태는 한국어 라벨
// - 주소는 "도로명 부분"만
// - orderId 대신 해시 식별자
// - riderId, 내부 타임스탬프는 라이더에게 의미 없어서 생략
public record RiderDeliveryResponse(
        Long id,
        String orderRef,
        String roadAddress,
        String statusLabel
) {
}
