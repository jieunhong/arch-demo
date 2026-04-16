package com.example.hexagonal.domain;

// 순수 도메인. JPA 없음.
public record Rider(
        Long id,
        String name,
        String phone,
        boolean available
) {
    public Rider markBusy() {
        return new Rider(id, name, phone, false);
    }

    public Rider markAvailable() {
        return new Rider(id, name, phone, true);
    }
}
