package com.example.hexagonal.application.port.inbound;

import com.example.hexagonal.domain.Delivery;

// "주어진 배달에 라이더를 배정한다" 유스케이스.
// layered에서는 changeStatus(ASSIGNED) + riderId 로 섞여 있던 행위를 명시적 유스케이스로 뺐다.
public interface AssignRiderUseCase {
    Delivery assign(Long deliveryId);
}
