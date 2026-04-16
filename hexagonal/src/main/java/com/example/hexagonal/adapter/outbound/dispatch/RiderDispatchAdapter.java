package com.example.hexagonal.adapter.outbound.dispatch;

import com.example.hexagonal.application.port.outbound.DispatchRiderPort;
import org.springframework.stereotype.Component;

// 외부 배차 시스템 호출 어댑터. 실제라면 RestTemplate / WebClient / gRPC.
// 이 클래스를 갈아끼워도 애플리케이션 서비스는 영향 없음 — 포트 뒤에 숨어있기 때문.
@Component
public class RiderDispatchAdapter implements DispatchRiderPort {

    @Override
    public Long requestNearestRider(String address) {
        System.out.println("[RiderDispatch] 주소=" + address + " 에 가까운 라이더 요청");
        return 1L;
    }

    @Override
    public void notifyReassignment(Long oldRiderId, Long newRiderId, Long deliveryId) {
        System.out.println("[RiderDispatch] deliveryId=" + deliveryId
                + " 재배차 old=" + oldRiderId + " new=" + newRiderId);
    }
}
