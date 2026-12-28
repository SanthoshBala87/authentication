package com.balasanthosh.enterpriseauthentication.controller;

import com.balasanthosh.enterpriseauthentication.dto.authentication.AccessAndRefreshToken;
import com.balasanthosh.enterpriseauthentication.dto.authentication.registration.RegistrationRequest;
import com.balasanthosh.enterpriseauthentication.dto.authentication.registration.RegistrationResponse;
import com.balasanthosh.enterpriseauthentication.security.ResponseCookieService;
import com.balasanthosh.enterpriseauthentication.service.RegistrationService;
import com.balasanthosh.enterpriseauthentication.utilities.mapper.RegistrationMapper;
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
@RequestMapping("/api/${app-api-version}/auth/register")
@RequiredArgsConstructor
public class RegistrationController {
    private final RegistrationService registrationService;
    private final ResponseCookieService responseCookieService;

    @PostMapping
    public ResponseEntity<RegistrationResponse> registration(@Valid @RequestBody RegistrationRequest registrationRequest) {
        AccessAndRefreshToken accessAndRefreshToken = registrationService.registration(registrationRequest);
        ResponseCookie responseCookie = responseCookieService.createCookie(accessAndRefreshToken.getRefreshToken());
        return ResponseEntity.status(HttpStatus.CREATED)
                .header(HttpHeaders.SET_COOKIE, responseCookie.toString())
                .body(RegistrationMapper.toResponse(accessAndRefreshToken.getAccessToken()));
    }

}
