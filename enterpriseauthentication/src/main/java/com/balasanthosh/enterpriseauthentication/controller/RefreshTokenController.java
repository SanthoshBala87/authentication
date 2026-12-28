package com.balasanthosh.enterpriseauthentication.controller;

import com.balasanthosh.enterpriseauthentication.entity.RefreshToken;
import com.balasanthosh.enterpriseauthentication.security.JwtAuthenticationService;
import com.balasanthosh.enterpriseauthentication.security.ResponseCookieService;
import com.balasanthosh.enterpriseauthentication.service.RefreshTokenService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/${app-api-version}/auth")
@RequiredArgsConstructor
public class RefreshTokenController {
    private final RefreshTokenService refreshTokenService;
    private final JwtAuthenticationService jwtAuthenticationService;
    private final ResponseCookieService responseCookieService;

    @GetMapping("/csrf")
    public void csrf(HttpServletRequest httpServletRequest) {
        CsrfToken csrfToken = (CsrfToken) httpServletRequest.getAttribute(CsrfToken.class.getName());
        csrfToken.getToken();
    }

    @PostMapping("/refresh")
    public ResponseEntity<Map<String, String>> refresh(@CookieValue(name = "refreshToken", required = false) String refreshToken) {
        RefreshToken oldRefreshToken = refreshTokenService.revokeRefreshToken(refreshToken);
        String newRawRefreshToken = refreshTokenService.generateRefreshToken(oldRefreshToken.getUser());
        String newAccessToken = jwtAuthenticationService.generateAccessToken(oldRefreshToken.getUser());
        ResponseCookie cookie = responseCookieService.createCookie(newRawRefreshToken);
        return ResponseEntity.status(HttpStatus.OK)
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(Map.of("accessToken", newAccessToken));
    }

}
