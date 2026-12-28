package com.balasanthosh.enterpriseauthentication.security;

import com.balasanthosh.enterpriseauthentication.entity.User;
import com.balasanthosh.enterpriseauthentication.service.RefreshTokenService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class OAuthSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {
    private final OAuthService oAuthService;
    private final RefreshTokenService refreshTokenService;
    private final ResponseCookieService responseCookieService;

    @Override
    public void onAuthenticationSuccess(@NonNull HttpServletRequest httpServletRequest, @NonNull HttpServletResponse httpServletResponse, @NonNull Authentication authentication) throws IOException {
        OAuth2AuthenticationToken oAuth2AuthenticationToken = (OAuth2AuthenticationToken) authentication;
        String provider = oAuth2AuthenticationToken.getAuthorizedClientRegistrationId();
        OAuth2User oAuth2User = oAuth2AuthenticationToken.getPrincipal();
        String email;
        String name;

        switch (provider) {
            case "google" -> {
                email = oAuth2User.getAttribute("email");
                name = oAuth2User.getAttribute("name");
            }
            case "github" -> {
                name = oAuth2User.getAttribute("name");
                if (StringUtils.isBlank(name)) {
                    name = oAuth2User.getAttribute("login");
                }
                email = oAuth2User.getAttribute("email");
                if (StringUtils.isBlank(email)) {
                    email = name+"@github.com";
                }
            }
            default -> throw new IllegalStateException("Unknown client");
        }
        if (StringUtils.isBlank(name) || StringUtils.isBlank(email)) {
            throw new IllegalStateException("Invalid name or email");
        }

        User user = oAuthService.processOAuthUser(name, email.trim().toLowerCase());
        String refreshToken = refreshTokenService.generateRefreshToken(user);
        ResponseCookie cookie = responseCookieService.createCookie(refreshToken);
        httpServletResponse.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
//        httpServletResponse.sendRedirect("http://localhost:8080/users/dashboard.html");for local
        httpServletResponse.sendRedirect("https://forbital.onrender.com/users/dashboard.html");
    }

}
