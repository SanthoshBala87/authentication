package com.balasanthosh.enterpriseauthentication.controller;

import com.balasanthosh.enterpriseauthentication.security.ResponseCookieService;
import com.balasanthosh.enterpriseauthentication.service.LogoutService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/${app-api-version}/auth/logout")
@RequiredArgsConstructor
public class LogoutController {
    private final LogoutService logoutService;
    private final ResponseCookieService responseCookieService;

    @PostMapping
    public ResponseEntity<String> logout(@CookieValue(name = "refreshToken", required = false) String rawRefreshToken, HttpServletRequest httpServletRequest) {
        logoutService.logout(httpServletRequest, rawRefreshToken);
        ResponseCookie cookie = responseCookieService.removeCookie();
        return ResponseEntity.status(HttpStatus.OK)
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body("Logged out successfully");
    }

}
