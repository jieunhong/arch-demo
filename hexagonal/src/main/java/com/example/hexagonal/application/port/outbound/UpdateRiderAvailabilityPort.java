package com.example.hexagonal.application.port.outbound;

public interface UpdateRiderAvailabilityPort {
    void markBusy(Long riderId);
    void markAvailable(Long riderId);
}
