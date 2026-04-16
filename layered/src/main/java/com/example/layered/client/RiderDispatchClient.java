package com.example.layered.client;

import org.springframework.stereotype.Component;

// 외부 배차 시스템 호출. 실제라면 RestTemplate / WebClient / gRPC.
// 여기서는 System.out으로 대체.
// Service는 이 @Component를 직접 주입받는다 — 도메인이 인프라에 딱 붙는다.
@Component
public class RiderDispatchClient {

    public Long requestNearestRider(String address) {
        System.out.println("[RiderDispatch] 주소=" + address + " 에 가까운 라이더 요청");
        return 1L;
    }

    public void notifyReassignment(Long oldRiderId, Long newRiderId, Long deliveryId) {
        System.out.println("[RiderDispatch] deliveryId=" + deliveryId
                + " 재배차 old=" + oldRiderId + " new=" + newRiderId);
    }
}