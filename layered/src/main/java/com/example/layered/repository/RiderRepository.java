package com.example.layered.repository;

import com.example.layered.domain.Rider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RiderRepository extends JpaRepository<Rider, Long> {
    List<Rider> findAllByAvailableTrue();
}