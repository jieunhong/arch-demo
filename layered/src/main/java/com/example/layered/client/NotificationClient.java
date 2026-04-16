package com.example.layered.client;

import org.springframework.stereotype.Component;

// SMS / 알림톡 발송. 채널을 바꾸려면 이 클래스를 바꾸거나 새 채널을 또 주입해야 한다.
// Service가 이걸 직접 호출하기 때문에, 알림 정책이 Service 곳곳에 흩어진다.
@Component
public class NotificationClient {

    public void sendToCustomer(Long orderId, String message) {
        System.out.println("[Notify-Customer] orderId=" + orderId + " message=" + message);
    }

    public void sendToRider(Long riderId, String message) {
        System.out.println("[Notify-Rider] riderId=" + riderId + " message=" + message);
    }
}