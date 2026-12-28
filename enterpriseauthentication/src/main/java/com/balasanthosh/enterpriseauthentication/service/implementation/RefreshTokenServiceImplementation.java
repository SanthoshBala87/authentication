package com.balasanthosh.enterpriseauthentication.service.implementation;

import com.balasanthosh.enterpriseauthentication.entity.RefreshToken;
import com.balasanthosh.enterpriseauthentication.entity.User;
import com.balasanthosh.enterpriseauthentication.exception.AccessForbiddenException;
import com.balasanthosh.enterpriseauthentication.repository.RefreshTokenRepository;
import com.balasanthosh.enterpriseauthentication.security.HashingService;
import com.balasanthosh.enterpriseauthentication.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenServiceImplementation implements RefreshTokenService {
    private final RefreshTokenRepository refreshTokenRepository;

    @Override
    public String generateRefreshToken(User user) {
        String rawRefreshToken = UUID.randomUUID().toString();
        String hashedRefreshToken = HashingService.sha256(rawRefreshToken);
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setHashedRefreshToken(hashedRefreshToken);
        refreshToken.setUser(user);
        refreshToken.setExpiration(Instant.now().plus(7, ChronoUnit.DAYS));
        refreshToken.setUsed(false);
        refreshTokenRepository.save(refreshToken);
        return rawRefreshToken;
    }

    @Override
    public RefreshToken validateRefreshToken(String rawRefreshToken) {
        if (StringUtils.isBlank(rawRefreshToken)) {
            throw new AccessForbiddenException("Invalid refresh token.\nLogin again");
        }
        String hashedRefreshToken = HashingService.sha256(rawRefreshToken);
        RefreshToken refreshToken = refreshTokenRepository.findByHashedRefreshToken(hashedRefreshToken).orElseThrow(() -> new AccessForbiddenException("Invalid refresh token.\nLogin again"));
        if (refreshToken.isUsed() || refreshToken.getExpiration().isBefore(Instant.now())) {
            throw new AccessForbiddenException("Refresh token expired.\nLogin again");
        }
        return refreshToken;
    }

    @Override
    public RefreshToken revokeRefreshToken(String rawRefreshToken) {
        RefreshToken refreshToken = validateRefreshToken(rawRefreshToken);
        refreshToken.setUsed(true);
        refreshTokenRepository.save(refreshToken);
        return refreshToken;
    }

}
