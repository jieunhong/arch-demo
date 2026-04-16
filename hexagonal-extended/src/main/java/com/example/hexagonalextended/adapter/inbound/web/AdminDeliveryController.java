package com.example.hexagonalextended.adapter.inbound.web;

import com.example.hexagonalextended.application.port.inbound.GetDeliveryUseCase;
import com.example.hexagonalextended.domain.Delivery;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// 관리자 대시보드용 입력 어댑터.
// 관리자에게는 마스킹 없이, 내부 상태 코드와 감사 로그 ID까지 노출한다.
@RestController
@RequestMapping("/admin/api/deliveries")
@RequiredArgsConstructor
public class AdminDeliveryController {

    private final GetDeliveryUseCase getDeliveryUseCase;

    @GetMapping("/{id}")
    public AdminDeliveryResponse get(@PathVariable Long id) {
        Delivery delivery = getDeliveryUseCase.get(id);
        // [PAIN POINT 2] 매핑 로직이 이 컨트롤러 안에 직접 박혀 있습니다.
        // 고객용은 DTO의 static from 에, 라이더용은 별도 ViewMapper 에 있습니다.
        // 같은 Delivery 도메인을 세 가지 방법으로 매핑하는 코드가 세 군데 흩어져 있습니다.
        // 도메인에 새 필드(예: deliveryFee)가 추가되면 세 곳 모두 찾아서 수정해야 합니다.
        return new AdminDeliveryResponse(
                delivery.id(),
                delivery.orderId(),
                delivery.riderId(),
                delivery.address(),
                delivery.status(),
                buildAuditId(delivery.id()),
                delivery.createdAt(),
                delivery.updatedAt()
        );
    }

    // [PAIN POINT 3] 감사 로그 ID 생성 규칙이 "관리자 컨트롤러"에 숨어 있습니다.
    // 이건 표현의 영역일까요, 도메인의 영역일까요? 만약 정산 CSV에서도 auditId가 필요해지면
    // 이 private static 메서드를 어디로 옮겨야 할지 애매해집니다.
    private static String buildAuditId(Long id) {
        return "AUDIT-" + id;
    }
}
