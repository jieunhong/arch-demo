package com.example.layered.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity
@Table(name = "rider")
@Getter
public class Rider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private boolean available;

    protected Rider() {
    }

    public Rider(String name, String phone) {
        this.name = name;
        this.phone = phone;
        this.available = true;
    }

    public void markBusy() {
        this.available = false;
    }

    public void markAvailable() {
        this.available = true;
    }
}