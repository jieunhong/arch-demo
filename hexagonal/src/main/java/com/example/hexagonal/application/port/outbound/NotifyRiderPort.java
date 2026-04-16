package com.example.hexagonal.application.port.outbound;

public interface NotifyRiderPort {
    void send(Long riderId, String message);
}
