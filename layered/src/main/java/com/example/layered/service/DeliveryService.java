package com.example.layered.service;

import com.example.layered.client.NotificationClient;
import com.example.layered.client.PaymentClient;
import com.example.layered.client.PointClient;
import com.example.layered.client.RiderDispatchClient;
import com.example.layered.domain.Delivery;
import com.example.layered.domain.DeliveryStatus;
import com.example.layered.domain.Rider;
import com.example.layered.dto.CancelDeliveryRequest;
import com.example.layered.dto.ChangeAddressRequest;
import com.example.layered.dto.ChangeStatusRequest;
import com.example.layered.dto.CreateDeliveryRequest;
import com.example.layered.dto.ReassignRiderRequest;
import com.example.layered.repository.DeliveryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

// 계층형의 "꽉 찬 Service" 전형.
// - 의존성 6개: Repository + 내부 Service + 외부 Client 4개.
// - 비즈니스 규칙(상태 전이), 오케스트레이션(여러 컴포넌트 조합), 외부 I/O가 한 클래스에 뒤엉켜 있음.
// - @Transactional 경계 안에서 외부 API를 호출해 정합성 리스크를 Service가 떠안음.
// - 도메인이 JPA 엔티티이기 때문에 순수 단위 테스트가 사실상 불가능 — Spring 컨텍스트와 DB 필요.
//
// 기능 하나 추가해보면 Controller / DTO / Entity / Repository / Service / Client 가운데
// 최소 3~4군데를 같이 고쳐야 한다. 그게 이 예제의 목적.
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class DeliveryService {

    private static final BigDecimal RIDER_REWARD_RATE = new BigDecimal("0.10");
    private static final BigDecimal CANCEL_PENALTY_RATE_AFTER_PICKUP = new BigDecimal("0.50");

    private final DeliveryRepository deliveryRepository;
    private final RiderService riderService;
    private final RiderDispatchClient riderDispatchClient;
    private final NotificationClient notificationClient;
    private final PaymentClient paymentClient;
    private final PointClient pointClient;

    @Transactional
    public Delivery create(CreateDeliveryRequest request) {
        Delivery delivery = new Delivery(
                request.orderId(),
                request.address(),
                request.deliveryFee(),
                request.estimatedArrivalAt()
        );
        Delivery saved = deliveryRepository.save(delivery);
        notificationClient.sendToCustomer(saved.getOrderId(), "배달이 접수되었습니다.");
        return saved;
    }

    public Delivery get(Long id) {
        return deliveryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Delivery not found: " + id));
    }

    public List<Delivery> list() {
        return deliveryRepository.findAll();
    }

    @Transactional
    public Delivery assignRider(Long id) {
        Delivery delivery = get(id);
        if (delivery.getStatus() != DeliveryStatus.PENDING) {
            throw new IllegalStateException("배차는 PENDING 상태에서만 가능합니다. 현재=" + delivery.getStatus());
        }
        Long riderId = riderDispatchClient.requestNearestRider(delivery.getAddress());
        Rider rider = riderService.get(riderId);
        riderService.markBusy(rider.getId());
        delivery.assignRider(rider.getId());
        notificationClient.sendToRider(rider.getId(), "새 배달이 배정되었습니다. orderId=" + delivery.getOrderId());
        notificationClient.sendToCustomer(delivery.getOrderId(), "라이더가 배정되었습니다.");
        return delivery;
    }

    @Transactional
    public Delivery changeStatus(Long id, ChangeStatusRequest request) {
        Delivery delivery = get(id);
        DeliveryStatus next = request.status();

        // 상태 전이 규칙 — Service에 들어가 있다. 도메인이 스스로 지키지 못한다.
        if (next == DeliveryStatus.PICKED_UP) {
            if (delivery.getStatus() != DeliveryStatus.ASSIGNED) {
                throw new IllegalStateException("픽업은 ASSIGNED 상태에서만 가능합니다.");
            }
            delivery.markPickedUp();
            notificationClient.sendToCustomer(delivery.getOrderId(), "라이더가 음식을 픽업했습니다.");
            return delivery;
        }

        if (next == DeliveryStatus.DELIVERED) {
            if (delivery.getStatus() != DeliveryStatus.PICKED_UP) {
                throw new IllegalStateException("배달 완료는 PICKED_UP 상태에서만 가능합니다.");
            }
            return complete(delivery);
        }

        if (next == DeliveryStatus.FAILED) {
            if (delivery.getStatus() != DeliveryStatus.PICKED_UP && delivery.getStatus() != DeliveryStatus.ASSIGNED) {
                throw new IllegalStateException("FAILED 처리는 ASSIGNED/PICKED_UP 상태에서만 가능합니다.");
            }
            delivery.markFailed("배달 실패");
            if (delivery.getRiderId() != null) {
                riderService.markAvailable(delivery.getRiderId());
                notificationClient.sendToRider(delivery.getRiderId(), "배달 실패 처리되었습니다.");
            }
            paymentClient.refund(delivery.getOrderId(), delivery.getDeliveryFee(), "배달 실패");
            notificationClient.sendToCustomer(delivery.getOrderId(), "배달이 실패 처리되어 환불됩니다.");
            return delivery;
        }

        // 다른 전이는 허용하지 않음 — cancel/reassign 은 전용 API.
        throw new IllegalArgumentException("지원하지 않는 상태 전이: " + next);
    }

    // "배달 완료" 한 번에 엮여 있는 일들:
    // 상태 전이 + 결제 확정 + 라이더 포인트 지급 + 라이더 가용 복귀 + 고객 알림.
    // 이 중 하나라도 바뀌면 이 메서드를 건드려야 한다. 그리고 이 메서드는 @Transactional 안에서
    // 외부 I/O(PG, 포인트, 알림)를 호출한다 — 정합성 리스크가 여기서 시작된다.
    private Delivery complete(Delivery delivery) {
        delivery.markDelivered();
        paymentClient.confirm(delivery.getOrderId(), delivery.getDeliveryFee());
        BigDecimal reward = delivery.getDeliveryFee().multiply(RIDER_REWARD_RATE);
        pointClient.earn(delivery.getRiderId(), reward);
        riderService.markAvailable(delivery.getRiderId());
        notificationClient.sendToCustomer(delivery.getOrderId(), "배달이 완료되었습니다.");
        notificationClient.sendToRider(delivery.getRiderId(), "배달이 완료되어 포인트가 적립되었습니다.");
        return delivery;
    }

    // 취소 정책이 상태별로 다르다. if-else가 쌓인다. 정책이 추가될 때마다 이 메서드가 자란다.
    @Transactional
    public Delivery cancel(Long id, CancelDeliveryRequest request) {
        Delivery delivery = get(id);

        switch (delivery.getStatus()) {
            case PENDING -> {
                delivery.markCancelled(request.reason());
                notificationClient.sendToCustomer(delivery.getOrderId(), "배달이 취소되었습니다.");
            }
            case ASSIGNED -> {
                delivery.markCancelled(request.reason());
                if (delivery.getRiderId() != null) {
                    riderService.markAvailable(delivery.getRiderId());
                    notificationClient.sendToRider(delivery.getRiderId(), "배달이 취소되었습니다.");
                }
                notificationClient.sendToCustomer(delivery.getOrderId(), "배달이 취소되었습니다.");
            }
            case PICKED_UP -> {
                // 픽업 이후 취소 — 페널티 후 환불. 라이더 포인트도 일부 차감.
                BigDecimal penalty = delivery.getDeliveryFee().multiply(CANCEL_PENALTY_RATE_AFTER_PICKUP);
                BigDecimal refundAmount = delivery.getDeliveryFee().subtract(penalty);
                paymentClient.refund(delivery.getOrderId(), refundAmount, request.reason());
                pointClient.revoke(delivery.getRiderId(), penalty.multiply(RIDER_REWARD_RATE), "픽업 후 취소");
                riderService.markAvailable(delivery.getRiderId());
                delivery.markCancelled(request.reason());
                notificationClient.sendToCustomer(delivery.getOrderId(),
                        "배달이 취소되었습니다. 페널티=" + penalty + " 환불=" + refundAmount);
                notificationClient.sendToRider(delivery.getRiderId(), "취소로 인한 포인트 차감이 반영되었습니다.");
            }
            case DELIVERED, FAILED, CANCELLED, REFUNDED ->
                    throw new IllegalStateException("취소할 수 없는 상태입니다. 현재=" + delivery.getStatus());
            default -> throw new IllegalStateException("미정의 상태: " + delivery.getStatus());
        }
        return delivery;
    }

    // 라이더 재배차. 이전 라이더 원복 + 새 라이더 확보 + 외부 시스템 통지 + 고객/라이더 알림.
    // 한 메서드에서 5개 컴포넌트를 오케스트레이션한다.
    @Transactional
    public Delivery reassignRider(Long id, ReassignRiderRequest request) {
        Delivery delivery = get(id);
        if (delivery.getStatus() != DeliveryStatus.ASSIGNED) {
            throw new IllegalStateException("재배차는 ASSIGNED 상태에서만 가능합니다.");
        }
        Long oldRiderId = delivery.getRiderId();
        if (oldRiderId != null) {
            riderService.markAvailable(oldRiderId);
            notificationClient.sendToRider(oldRiderId, "다른 라이더로 재배정되었습니다. 사유=" + request.reason());
        }
        Rider newRider = riderService.get(request.newRiderId());
        riderService.markBusy(newRider.getId());
        delivery.assignRider(newRider.getId());
        riderDispatchClient.notifyReassignment(oldRiderId, newRider.getId(), delivery.getId());
        notificationClient.sendToRider(newRider.getId(), "새 배달이 재배정되었습니다. orderId=" + delivery.getOrderId());
        notificationClient.sendToCustomer(delivery.getOrderId(), "라이더가 변경되었습니다.");
        return delivery;
    }

    // 주소 변경은 PENDING 상태에서만 가능. 정책이 Service에 있다.
    @Transactional
    public Delivery changeAddress(Long id, ChangeAddressRequest request) {
        Delivery delivery = get(id);
        if (delivery.getStatus() != DeliveryStatus.PENDING) {
            throw new IllegalStateException("주소 변경은 PENDING 상태에서만 가능합니다.");
        }
        delivery.changeAddress(request.address());
        notificationClient.sendToCustomer(delivery.getOrderId(), "배달 주소가 변경되었습니다.");
        return delivery;
    }

    @Transactional
    public void delete(Long id) {
        deliveryRepository.deleteById(id);
    }

    // 통계 — Service에 조회/집계까지 다 들어있다.
    public Map<DeliveryStatus, Long> countByStatus() {
        return Map.of(
                DeliveryStatus.PENDING, deliveryRepository.countByStatus(DeliveryStatus.PENDING),
                DeliveryStatus.ASSIGNED, deliveryRepository.countByStatus(DeliveryStatus.ASSIGNED),
                DeliveryStatus.PICKED_UP, deliveryRepository.countByStatus(DeliveryStatus.PICKED_UP),
                DeliveryStatus.DELIVERED, deliveryRepository.countByStatus(DeliveryStatus.DELIVERED),
                DeliveryStatus.FAILED, deliveryRepository.countByStatus(DeliveryStatus.FAILED),
                DeliveryStatus.CANCELLED, deliveryRepository.countByStatus(DeliveryStatus.CANCELLED),
                DeliveryStatus.REFUNDED, deliveryRepository.countByStatus(DeliveryStatus.REFUNDED)
        );
    }

    public List<Delivery> listByRider(Long riderId) {
        return deliveryRepository.findAllByRiderId(riderId);
    }

    public List<Delivery> listInPeriod(LocalDateTime from, LocalDateTime to) {
        return deliveryRepository.findAllByCreatedAtBetween(from, to);
    }
}