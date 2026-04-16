package com.example.clean.adapter.presenter;

import com.example.clean.entity.DeliveryStatus;

import java.time.LocalDateTime;

// Presenter가 생성하는 ViewModel.
// UseCase의 ResponseModel과 달리, 이미 UI/HTTP 표현을 의식한 모양이다.
// (여기선 같아 보이지만, 날짜 포맷이나 enum 변환을 더할 때 차이가 명확해진다.)
public record DeliveryViewModel(
        Long id,
        Long orderId,
        Long riderId,
        String address,
        DeliveryStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
