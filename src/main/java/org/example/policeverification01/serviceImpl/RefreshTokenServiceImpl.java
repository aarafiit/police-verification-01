package org.example.policeverification01.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.example.policeverification01.dto.RefreshTokenDto;
import org.example.policeverification01.entity.RefreshToken;
import org.example.policeverification01.entity.User;
import org.example.policeverification01.mapper.RefreshTokenMapper;
import org.example.policeverification01.repo.RefreshTokenRepository;
import org.example.policeverification01.repo.UserRepository;
import org.example.policeverification01.service.RefreshTokenService;
import org.example.policeverification01.util.SecurityUtil;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final SecurityUtil securityUtil;
    private final RefreshTokenRepository refreshTokenRepository;
    private final UserDetailsServiceImpl userDetailsService;
    private final RefreshTokenMapper refreshTokenMapper;
    private final UserRepository userRepository;

    @Override
    public RefreshTokenDto createRefreshToken(String pin) {
        User user = userRepository.findByPin(pin)
                .orElseThrow(() -> new RuntimeException("User not found with pin: " + pin));

        UserDetails userDetails = userDetailsService.userToUserDetails(user);
        refreshTokenRepository.findByUserIdAndExpiryDateAfter(user.getId(), Instant.now())
                .ifPresent(refreshTokenRepository::delete);

        Map<String,Object> claims = Map.of("roles",userDetails.getAuthorities());

        String refreshToken = securityUtil.generateToken(userDetails.getUsername(),claims,true);

        RefreshTokenDto refreshTokenDto = new RefreshTokenDto();
        refreshTokenDto.setToken(refreshToken);
        refreshTokenDto.setUserId(user.getId());
        refreshTokenDto.setExpiryDate(securityUtil.extractExpiration(refreshToken).toInstant());
        RefreshToken refreshTokenEntity = refreshTokenMapper.toEntity(refreshTokenDto,user);
        refreshTokenRepository.save(refreshTokenEntity);
        return refreshTokenDto;
    }
}
