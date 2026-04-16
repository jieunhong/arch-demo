package com.example.hexagonal.adapter.inbound.web;

import com.example.hexagonal.application.port.inbound.AssignRiderUseCase;
import com.example.hexagonal.application.port.inbound.CancelDeliveryCommand;
import com.example.hexagonal.application.port.inbound.CancelDeliveryUseCase;
import com.example.hexagonal.application.port.inbound.ChangeAddressCommand;
import com.example.hexagonal.application.port.inbound.ChangeAddressUseCase;
import com.example.hexagonal.application.port.inbound.CompleteDeliveryUseCase;
import com.example.hexagonal.application.port.inbound.CreateDeliveryCommand;
import com.example.hexagonal.application.port.inbound.CreateDeliveryUseCase;
import com.example.hexagonal.application.port.inbound.DeleteDeliveryUseCase;
import com.example.hexagonal.application.port.inbound.DeliveryStatisticsUseCase;
import com.example.hexagonal.application.port.inbound.FailDeliveryCommand;
import com.example.hexagonal.application.port.inbound.FailDeliveryUseCase;
import com.example.hexagonal.application.port.inbound.GetDeliveryUseCase;
import com.example.hexagonal.application.port.inbound.MarkPickedUpUseCase;
import com.example.hexagonal.application.port.inbound.ReassignRiderCommand;
import com.example.hexagonal.application.port.inbound.ReassignRiderUseCase;
import com.example.hexagonal.domain.DeliveryStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

// 입력 어댑터: 유스케이스 인터페이스만 의존.
// 엔드포인트는 유스케이스 단위로 명확히 쪼개져 있다 — "PATCH /status로 뭘 하는지는 바디를 봐야 안다"가 아님.
@RestController
@RequestMapping("/deliveries")
@RequiredArgsConstructor
public class DeliveryController {

    private final CreateDeliveryUseCase createDeliveryUseCase;
    private final GetDeliveryUseCase getDeliveryUseCase;
    private final DeleteDeliveryUseCase deleteDeliveryUseCase;
    private final AssignRiderUseCase assignRiderUseCase;
    private final MarkPickedUpUseCase markPickedUpUseCase;
    private final CompleteDeliveryUseCase completeDeliveryUseCase;
    private final FailDeliveryUseCase failDeliveryUseCase;
    private final CancelDeliveryUseCase cancelDeliveryUseCase;
    private final ReassignRiderUseCase reassignRiderUseCase;
    private final ChangeAddressUseCase changeAddressUseCase;
    private final DeliveryStatisticsUseCase deliveryStatisticsUseCase;

    @PostMapping
    public DeliveryWebResponse create(@RequestBody CreateDeliveryWebRequest request) {
        return DeliveryWebResponse.from(
                createDeliveryUseCase.create(new CreateDeliveryCommand(
                        request.orderId(), request.address(), request.deliveryFee(), request.estimatedArrivalAt()
                ))
        );
    }

    @GetMapping("/{id}")
    public DeliveryWebResponse get(@PathVariable Long id) {
        return DeliveryWebResponse.from(getDeliveryUseCase.get(id));
    }

    @GetMapping
    public List<DeliveryWebResponse> list() {
        return getDeliveryUseCase.list().stream().map(DeliveryWebResponse::from).toList();
    }

    @PostMapping("/{id}/assign")
    public DeliveryWebResponse assign(@PathVariable Long id) {
        return DeliveryWebResponse.from(assignRiderUseCase.assign(id));
    }

    @PostMapping("/{id}/picked-up")
    public DeliveryWebResponse markPickedUp(@PathVariable Long id) {
        return DeliveryWebResponse.from(markPickedUpUseCase.markPickedUp(id));
    }

    @PostMapping("/{id}/complete")
    public DeliveryWebResponse complete(@PathVariable Long id) {
        return DeliveryWebResponse.from(completeDeliveryUseCase.complete(id));
    }

    @PostMapping("/{id}/fail")
    public DeliveryWebResponse fail(@PathVariable Long id, @RequestBody FailWebRequest request) {
        return DeliveryWebResponse.from(failDeliveryUseCase.fail(new FailDeliveryCommand(id, request.reason())));
    }

    @PostMapping("/{id}/cancel")
    public DeliveryWebResponse cancel(@PathVariable Long id, @RequestBody CancelWebRequest request) {
        return DeliveryWebResponse.from(cancelDeliveryUseCase.cancel(new CancelDeliveryCommand(id, request.reason())));
    }

    @PostMapping("/{id}/reassign")
    public DeliveryWebResponse reassign(@PathVariable Long id, @RequestBody ReassignWebRequest request) {
        return DeliveryWebResponse.from(
                reassignRiderUseCase.reassign(new ReassignRiderCommand(id, request.newRiderId(), request.reason()))
        );
    }

    @PatchMapping("/{id}/address")
    public DeliveryWebResponse changeAddress(@PathVariable Long id, @RequestBody ChangeAddressWebRequest request) {
        return DeliveryWebResponse.from(
                changeAddressUseCase.changeAddress(new ChangeAddressCommand(id, request.address()))
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deleteDeliveryUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/stats/by-status")
    public Map<DeliveryStatus, Long> countByStatus() {
        return deliveryStatisticsUseCase.countByStatus();
    }

    @GetMapping("/stats/by-rider/{riderId}")
    public List<DeliveryWebResponse> listByRider(@PathVariable Long riderId) {
        return deliveryStatisticsUseCase.listByRider(riderId).stream().map(DeliveryWebResponse::from).toList();
    }

    @GetMapping("/stats/period")
    public List<DeliveryWebResponse> listInPeriod(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to
    ) {
        return deliveryStatisticsUseCase.listInPeriod(from, to).stream().map(DeliveryWebResponse::from).toList();
    }
}
