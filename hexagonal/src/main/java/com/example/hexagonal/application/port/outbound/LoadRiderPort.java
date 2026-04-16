package com.example.hexagonal.application.port.outbound;

import com.example.hexagonal.domain.Rider;

import java.util.Optional;

public interface LoadRiderPort {
    Optional<Rider> load(Long id);
}
