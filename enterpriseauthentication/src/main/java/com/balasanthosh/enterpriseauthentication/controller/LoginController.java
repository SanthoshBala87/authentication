package com.balasanthosh.enterpriseauthentication.controller;

import com.balasanthosh.enterpriseauthentication.dto.authentication.AccessAndRefreshToken;
import com.balasanthosh.enterpriseauthentication.dto.authentication.login.LoginRequest;
import com.balasanthosh.enterpriseauthentication.dto.authentication.login.LoginResponse;
import com.balasanthosh.enterpriseauthentication.security.ResponseCookieService;
import com.balasanthosh.enterpriseauthentication.service.LoginService;
import com.balasanthosh.enterpriseauthentication.utilities.mapper.LoginMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/${app-api-version}/auth/login")
@RequiredArgsConstructor
public class LoginController {
    private final LoginService loginService;
    private final ResponseCookieService responseCookieService;

    @PostMapping
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        AccessAndRefreshToken accessAndRefreshToken = loginService.login(loginRequest);
        ResponseCookie cookie = responseCookieService.createCookie(accessAndRefreshToken.getRefreshToken());
        return ResponseEntity.status(HttpStatus.OK)
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(LoginMapper.toResponse(accessAndRefreshToken.getAccessToken()));
    }

}
