package com.pheladi.scamalertapi.dto;

import com.pheladi.scamalertapi.model.Scam;

import java.time.Instant;

public record ScamResponse(
        Long id,
        String title,
        String description,
        String location,
        String category,
        String phone,
        String email,
        Instant createdAt
) {

    public static ScamResponse from(Scam scam) {
        return new ScamResponse(
                scam.getId(),
                scam.getTitle(),
                scam.getDescription(),
                scam.getLocation(),
                scam.getCategory(),
                scam.getPhone(),
                scam.getEmail(),
                scam.getCreatedAt()
        );
    }
}