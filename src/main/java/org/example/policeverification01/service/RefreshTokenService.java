package org.example.policeverification01.service;

import org.example.policeverification01.dto.RefreshTokenDto;
import org.example.policeverification01.entity.RefreshToken;

public interface RefreshTokenService {
    RefreshTokenDto createRefreshToken(String pin);
}
