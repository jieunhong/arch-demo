package com.example.hexagonal.adapter.inbound.web;

public record ReassignWebRequest(
        Long newRiderId,
        String reason
) {
}
