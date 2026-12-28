package com.balasanthosh.enterpriseauthentication.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class OAuthFailureHandler extends SimpleUrlAuthenticationFailureHandler {
    @Override
    public void onAuthenticationFailure(@NonNull HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse,@NonNull  AuthenticationException authenticationException) throws IOException {
//        httpServletResponse.sendRedirect("http://localhost:8080/index.html"); for local
        httpServletResponse.sendRedirect("https://forbital.onrender.com/index.html?oauth=failed");
    }
}
