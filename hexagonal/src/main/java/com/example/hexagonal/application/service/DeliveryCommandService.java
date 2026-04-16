package com.example.hexagonal.application.service;

import com.example.hexagonal.application.port.inbound.AssignRiderUseCase;
import com.example.hexagonal.application.port.inbound.CancelDeliveryCommand;
import com.example.hexagonal.application.port.inbound.CancelDeliveryUseCase;
import com.example.hexagonal.application.port.inbound.ChangeAddressCommand;
import com.example.hexagonal.application.port.inbound.ChangeAddressUseCase;
import com.example.hexagonal.application.port.inbound.CompleteDeliveryUseCase;
import com.example.hexagonal.application.port.inbound.CreateDeliveryCommand;
import com.example.hexagonal.application.port.inbound.CreateDeliveryUseCase;
import com.example.hexagonal.application.port.inbound.DeleteDeliveryUseCase;
import com.example.hexagonal.application.port.inbound.FailDeliveryCommand;
import com.example.hexagonal.application.port.inbound.FailDeliveryUseCase;
import com.example.hexagonal.application.port.inbound.MarkPickedUpUseCase;
import com.example.hexagonal.application.port.inbound.ReassignRiderCommand;
import com.example.hexagonal.application.port.inbound.ReassignRiderUseCase;
import com.example.hexagonal.application.port.outbound.DeleteDeliveryPort;
import com.example.hexagonal.application.port.outbound.DispatchRiderPort;
import com.example.hexagonal.application.port.outbound.LoadDeliveryPort;
import com.example.hexagonal.application.port.outbound.LoadRiderPort;
import com.example.hexagonal.application.port.outbound.NotifyCustomerPort;
import com.example.hexagonal.application.port.outbound.NotifyRiderPort;
import com.example.hexagonal.application.port.outbound.PaymentPort;
import com.example.hexagonal.application.port.outbound.RiderRewardPort;
import com.example.hexagonal.application.port.outbound.SaveDeliveryPort;
import com.example.hexagonal.application.port.outbound.UpdateRiderAvailabilityPort;
import com.example.hexagonal.domain.Delivery;
import com.example.hexagonal.domain.Rider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

// 쓰기 유스케이스를 모아놓은 애플리케이션 서비스.
// - JPA도, HTTP도, SMS SDK도 알지 못한다. 포트만 조합한다.
// - 상태 전이 규칙은 도메인(Delivery record)에 있고, Service는 오케스트레이션만 담당.
// - 테스트할 때는 포트에 Fake를 주입하면 된다. Spring 컨텍스트 불필요.
@Service
@Transactional
@RequiredArgsConstructor
public class DeliveryCommandService implements
        CreateDeliveryUseCase,
        DeleteDeliveryUseCase,
        AssignRiderUseCase,
        MarkPickedUpUseCase,
        CompleteDeliveryUseCase,
        FailDeliveryUseCase,
        CancelDeliveryUseCase,
        ReassignRiderUseCase,
        ChangeAddressUseCase {

    private static final BigDecimal RIDER_REWARD_RATE = new BigDecimal("0.10");
    private static final BigDecimal CANCEL_PENALTY_RATE_AFTER_PICKUP = new BigDecimal("0.50");

    private final LoadDeliveryPort loadDeliveryPort;
    private final SaveDeliveryPort saveDeliveryPort;
    private final DeleteDeliveryPort deleteDeliveryPort;
    private final LoadRiderPort loadRiderPort;
    private final UpdateRiderAvailabilityPort updateRiderAvailabilityPort;
    private final DispatchRiderPort dispatchRiderPort;
    private final NotifyCustomerPort notifyCustomerPort;
    private final NotifyRiderPort notifyRiderPort;
    private final PaymentPort paymentPort;
    private final RiderRewardPort riderRewardPort;

    @Override
    public Delivery create(CreateDeliveryCommand command) {
        Delivery created = Delivery.create(
                command.orderId(),
                command.address(),
                command.deliveryFee(),
                command.estimatedArrivalAt()
        );
        Delivery saved = saveDeliveryPort.save(created);
        notifyCustomerPort.send(saved.orderId(), "배달이 접수되었습니다.");
        return saved;
    }

    @Override
    public void delete(Long id) {
        deleteDeliveryPort.delete(id);
    }

    @Override
    public Delivery assign(Long deliveryId) {
        Delivery delivery = load(deliveryId);
        Long riderId = dispatchRiderPort.requestNearestRider(delivery.address());
        Rider rider = loadRiderPort.load(riderId)
                .orElseThrow(() -> new IllegalArgumentException("Rider not found: " + riderId));
        Delivery assigned = delivery.assignTo(rider.id());
        updateRiderAvailabilityPort.markBusy(rider.id());
        Delivery saved = saveDeliveryPort.save(assigned);
        notifyRiderPort.send(rider.id(), "새 배달이 배정되었습니다. orderId=" + saved.orderId());
        notifyCustomerPort.send(saved.orderId(), "라이더가 배정되었습니다.");
        return saved;
    }

    @Override
    public Delivery markPickedUp(Long deliveryId) {
        Delivery delivery = load(deliveryId);
        Delivery pickedUp = delivery.markPickedUp();
        Delivery saved = saveDeliveryPort.save(pickedUp);
        notifyCustomerPort.send(saved.orderId(), "라이더가 음식을 픽업했습니다.");
        return saved;
    }

    @Override
    public Delivery complete(Long deliveryId) {
        Delivery delivery = load(deliveryId);
        Delivery delivered = delivery.markDelivered();
        Delivery saved = saveDeliveryPort.save(delivered);
        paymentPort.confirm(saved.orderId(), saved.deliveryFee());
        BigDecimal reward = saved.deliveryFee().multiply(RIDER_REWARD_RATE);
        riderRewardPort.earn(saved.riderId(), reward);
        updateRiderAvailabilityPort.markAvailable(saved.riderId());
        notifyCustomerPort.send(saved.orderId(), "배달이 완료되었습니다.");
        notifyRiderPort.send(saved.riderId(), "배달이 완료되어 포인트가 적립되었습니다.");
        return saved;
    }

    @Override
    public Delivery fail(FailDeliveryCommand command) {
        Delivery delivery = load(command.deliveryId());
        Delivery failed = delivery.markFailed(command.reason());
        Delivery saved = saveDeliveryPort.save(failed);
        if (saved.riderId() != null) {
            updateRiderAvailabilityPort.markAvailable(saved.riderId());
            notifyRiderPort.send(saved.riderId(), "배달 실패 처리되었습니다.");
        }
        paymentPort.refund(saved.orderId(), saved.deliveryFee(), command.reason());
        notifyCustomerPort.send(saved.orderId(), "배달이 실패 처리되어 환불됩니다.");
        return saved;
    }

    // 취소 정책: 상태별로 수반 효과가 다르다.
    // 정책 판단은 도메인이(cancellable, markCancelled), 부수 효과는 Service가 오케스트레이션.
    @Override
    public Delivery cancel(CancelDeliveryCommand command) {
        Delivery delivery = load(command.deliveryId());
        switch (delivery.status()) {
            case PENDING -> { /* 부수 효과 없음 */ }
            case ASSIGNED -> {
                if (delivery.riderId() != null) {
                    updateRiderAvailabilityPort.markAvailable(delivery.riderId());
                    notifyRiderPort.send(delivery.riderId(), "배달이 취소되었습니다.");
                }
            }
            case PICKED_UP -> {
                BigDecimal penalty = delivery.deliveryFee().multiply(CANCEL_PENALTY_RATE_AFTER_PICKUP);
                BigDecimal refundAmount = delivery.deliveryFee().subtract(penalty);
                paymentPort.refund(delivery.orderId(), refundAmount, command.reason());
                riderRewardPort.revoke(delivery.riderId(), penalty.multiply(RIDER_REWARD_RATE), "픽업 후 취소");
                updateRiderAvailabilityPort.markAvailable(delivery.riderId());
                notifyRiderPort.send(delivery.riderId(), "취소로 인한 포인트 차감이 반영되었습니다.");
            }
            default -> { /* markCancelled가 도메인 단에서 IllegalStateException */ }
        }
        Delivery cancelled = delivery.markCancelled(command.reason());
        Delivery saved = saveDeliveryPort.save(cancelled);
        notifyCustomerPort.send(saved.orderId(), "배달이 취소되었습니다.");
        return saved;
    }

    @Override
    public Delivery reassign(ReassignRiderCommand command) {
        Delivery delivery = load(command.deliveryId());
        Long oldRiderId = delivery.riderId();
        if (oldRiderId != null) {
            updateRiderAvailabilityPort.markAvailable(oldRiderId);
            notifyRiderPort.send(oldRiderId, "다른 라이더로 재배정되었습니다. 사유=" + command.reason());
        }
        Rider newRider = loadRiderPort.load(command.newRiderId())
                .orElseThrow(() -> new IllegalArgumentException("Rider not found: " + command.newRiderId()));
        Delivery reassigned = delivery.reassignTo(newRider.id());
        updateRiderAvailabilityPort.markBusy(newRider.id());
        Delivery saved = saveDeliveryPort.save(reassigned);
        dispatchRiderPort.notifyReassignment(oldRiderId, newRider.id(), saved.id());
        notifyRiderPort.send(newRider.id(), "새 배달이 재배정되었습니다. orderId=" + saved.orderId());
        notifyCustomerPort.send(saved.orderId(), "라이더가 변경되었습니다.");
        return saved;
    }

    @Override
    public Delivery changeAddress(ChangeAddressCommand command) {
        Delivery delivery = load(command.deliveryId());
        Delivery updated = delivery.changeAddress(command.address());
        Delivery saved = saveDeliveryPort.save(updated);
        notifyCustomerPort.send(saved.orderId(), "배달 주소가 변경되었습니다.");
        return saved;
    }

    private Delivery load(Long id) {
        return loadDeliveryPort.load(id)
                .orElseThrow(() -> new IllegalArgumentException("Delivery not found: " + id));
    }
}
