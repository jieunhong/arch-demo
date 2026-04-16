package com.example.hexagonal.adapter.outbound.notification;

import com.example.hexagonal.application.port.outbound.NotifyCustomerPort;
import com.example.hexagonal.application.port.outbound.NotifyRiderPort;
import org.springframework.stereotype.Component;

// 고객/라이더 알림 어댑터.
// 채널 교체(SMS → 카카오 알림톡)는 이 클래스 구현만 바꾸면 끝. 애플리케이션 서비스는 건드리지 않는다.
@Component
public class NotificationAdapter implements NotifyCustomerPort, NotifyRiderPort {

    @Override
    public void send(Long orderIdOrRiderId, String message) {
        System.out.println("[Notify] target=" + orderIdOrRiderId + " message=" + message);
    }
}
