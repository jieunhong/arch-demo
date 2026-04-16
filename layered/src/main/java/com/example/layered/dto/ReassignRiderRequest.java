package com.example.layered.dto;

public record ReassignRiderRequest(
        Long newRiderId,
        String reason
) {
}