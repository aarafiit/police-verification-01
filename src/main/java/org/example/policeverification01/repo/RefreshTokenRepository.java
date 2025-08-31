package org.example.policeverification01.repo;

import org.example.policeverification01.entity.RefreshToken;
import org.example.policeverification01.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByToken(String token);
    Optional<RefreshToken> findByUserId(Long userId);

    Optional<RefreshToken> findByUserIdAndExpiryDateAfter(Long userId, Instant now);

    void deleteByUser(User user);
}
