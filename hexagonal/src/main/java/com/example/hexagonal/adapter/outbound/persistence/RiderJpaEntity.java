package com.example.hexagonal.adapter.outbound.persistence;

import com.example.hexagonal.domain.Rider;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "rider")
public class RiderJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private boolean available;

    protected RiderJpaEntity() {
    }

    private RiderJpaEntity(Long id, String name, String phone, boolean available) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.available = available;
    }

    public static RiderJpaEntity from(Rider rider) {
        return new RiderJpaEntity(rider.id(), rider.name(), rider.phone(), rider.available());
    }

    public Rider toDomain() {
        return new Rider(id, name, phone, available);
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
