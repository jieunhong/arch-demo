package com.example.layered.service;

import com.example.layered.domain.Rider;
import com.example.layered.repository.RiderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// 단순 조회/가용 상태 변경. DeliveryService가 직접 이걸 의존한다.
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class RiderService {

    private final RiderRepository riderRepository;

    public Rider get(Long id) {
        return riderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Rider not found: " + id));
    }

    @Transactional
    public void markBusy(Long riderId) {
        Rider rider = get(riderId);
        rider.markBusy();
    }

    @Transactional
    public void markAvailable(Long riderId) {
        Rider rider = get(riderId);
        rider.markAvailable();
    }
}