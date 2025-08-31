package org.example.policeverification01.mapper;

import org.example.policeverification01.dto.RefreshTokenDto;
import org.example.policeverification01.entity.RefreshToken;
import org.example.policeverification01.entity.User;
import org.springframework.stereotype.Component;
@Component
public class RefreshTokenMapper {
    public RefreshToken toEntity(RefreshTokenDto dto, User user) {
        if (dto == null) {
            return null;
        }
        RefreshToken entity = new RefreshToken();
        entity.setToken(dto.getToken());
        entity.setExpiryDate(dto.getExpiryDate());
        entity.setUser(user);
        return entity;
    }

    public RefreshTokenDto toDto(RefreshToken entity) {
        if (entity == null) {
            return null;
        }
        RefreshTokenDto dto = new RefreshTokenDto();
        dto.setToken(entity.getToken());
        dto.setExpiryDate(entity.getExpiryDate());
        dto.setUserId(entity.getUser().getId());
        return dto;
    }
}
