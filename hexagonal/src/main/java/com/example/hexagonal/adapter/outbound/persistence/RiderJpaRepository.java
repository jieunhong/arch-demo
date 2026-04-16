package com.example.hexagonal.adapter.outbound.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RiderJpaRepository extends JpaRepository<RiderJpaEntity, Long> {
}
