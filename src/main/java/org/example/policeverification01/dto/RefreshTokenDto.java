package org.example.policeverification01.dto;

import lombok.Data;

import java.time.Instant;

@Data
public class RefreshTokenDto {
    private String token;
    private Instant expiryDate;
    private Long userId;
}
