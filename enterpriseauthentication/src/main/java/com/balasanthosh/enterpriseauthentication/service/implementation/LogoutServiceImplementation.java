package com.balasanthosh.enterpriseauthentication.service.implementation;

import com.balasanthosh.enterpriseauthentication.entity.RevokeAccessToken;
import com.balasanthosh.enterpriseauthentication.exception.DuplicateResourceException;
import com.balasanthosh.enterpriseauthentication.repository.RevokeAccessTokenRepository;
import com.balasanthosh.enterpriseauthentication.security.JwtAuthenticationService;
import com.balasanthosh.enterpriseauthentication.service.LogoutService;
import com.balasanthosh.enterpriseauthentication.service.RefreshTokenService;
import com.balasanthosh.enterpriseauthentication.utilities.Validation;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LogoutServiceImplementation implements LogoutService {
    private final RefreshTokenService refreshTokenService;
    private final RevokeAccessTokenRepository revokeAccessTokenRepository;
    private final JwtAuthenticationService jwtAuthenticationService;

    @Override
    public void logout(HttpServletRequest httpServletRequest, String rawRefreshToken) {
        Validation.validateString(rawRefreshToken);
        String authHeader = httpServletRequest.getHeader("Authorization");
        if (StringUtils.isBlank(authHeader) || !authHeader.startsWith("Bearer ")) {
            throw new BadCredentialsException("Invalid token");
        }
        String accessToken = authHeader.substring(7);
        Validation.validateString(accessToken);
        Claims claims = jwtAuthenticationService.extractAndValidateClaims(accessToken);
        String id = claims.getId();
        if (revokeAccessTokenRepository.existsByAccessTokenId(id)) {
            throw new DuplicateResourceException("Token expired");
        }
        refreshTokenService.revokeRefreshToken(rawRefreshToken.trim());
        RevokeAccessToken revokeAccessToken = new RevokeAccessToken();
        revokeAccessToken.setAccessTokenId(id);
        revokeAccessTokenRepository.save(revokeAccessToken);
    }

}
