package com.balasanthosh.enterpriseauthentication.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class ResponseCookieService {
    @Value("${app-api-version}")
    private String version;

    public ResponseCookie createCookie(String refreshToken) {
        final String path = "/api/" + version + "/auth";
        return ResponseCookie.from("refreshToken", refreshToken)
                .httpOnly(true)
                .secure(true)
//                .secure(false) for local
                .path(path)
                .maxAge(Duration.ofDays(7))
                .sameSite("Lax")
                .build();
    }

    public ResponseCookie removeCookie() {
        final String path = "/api/" + version + "/auth";
        return ResponseCookie.from("refreshToken", "")
                .httpOnly(true)
                .secure(true)
                //                .secure(false) for local
                .path(path)
                .maxAge(0)
                .sameSite("Lax")
                .build();
    }
}
