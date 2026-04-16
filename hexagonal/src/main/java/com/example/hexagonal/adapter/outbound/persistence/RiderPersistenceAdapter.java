package com.example.hexagonal.adapter.outbound.persistence;

import com.example.hexagonal.application.port.outbound.LoadRiderPort;
import com.example.hexagonal.application.port.outbound.UpdateRiderAvailabilityPort;
import com.example.hexagonal.domain.Rider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RiderPersistenceAdapter implements LoadRiderPort, UpdateRiderAvailabilityPort {

    private final RiderJpaRepository riderJpaRepository;

    @Override
    public Optional<Rider> load(Long id) {
        return riderJpaRepository.findById(id).map(RiderJpaEntity::toDomain);
    }

    @Override
    @Transactional
    public void markBusy(Long riderId) {
        RiderJpaEntity rider = riderJpaRepository.findById(riderId)
                .orElseThrow(() -> new IllegalArgumentException("Rider not found: " + riderId));
        rider.setAvailable(false);
    }

    @Override
    @Transactional
    public void markAvailable(Long riderId) {
        RiderJpaEntity rider = riderJpaRepository.findById(riderId)
                .orElseThrow(() -> new IllegalArgumentException("Rider not found: " + riderId));
        rider.setAvailable(true);
    }
}
