package com.example.hexagonalextended.adapter.inbound.web;

import com.example.hexagonalextended.application.port.inbound.GetDeliveryUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// 라이더 앱용 입력 어댑터.
// 매핑은 RiderDeliveryViewMapper 가 맡는다.
@RestController
@RequestMapping("/rider/api/deliveries")
@RequiredArgsConstructor
public class RiderDeliveryController {

    private final GetDeliveryUseCase getDeliveryUseCase;
    private final RiderDeliveryViewMapper viewMapper;

    @GetMapping("/{id}")
    public RiderDeliveryResponse get(@PathVariable Long id) {
        // [PAIN POINT 5] 같은 UseCase 호출 한 줄인데, 채널마다 매핑 진입점이 완전히 다릅니다.
        // - 고객: CustomerDeliveryResponse.from(...)  (DTO 안의 static 메서드)
        // - 관리자: AdminDeliveryController 안에 직접 new ... (+ private static buildAuditId)
        // - 라이더: 별도 @Component 매퍼 호출
        // 주니어들이 각자 "이 채널은 이렇게 짜면 편하지" 방식으로 붙이면서 자연스럽게 이렇게 됩니다.
        // 이 편차는 의도된 게 아니라 방치된 결과입니다.
        return viewMapper.toResponse(getDeliveryUseCase.get(id));
    }
}
