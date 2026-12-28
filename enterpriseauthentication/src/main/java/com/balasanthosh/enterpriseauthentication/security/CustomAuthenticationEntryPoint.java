package com.balasanthosh.enterpriseauthentication.security;

import com.balasanthosh.enterpriseauthentication.exception.ExceptionResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {
    private final ObjectMapper objectMapper;

    public void commence(@NonNull HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse,@NonNull  AuthenticationException authenticationException) throws IOException {
        httpServletResponse.setStatus(HttpStatus.UNAUTHORIZED.value());
        httpServletResponse.setContentType("application/json");
        ExceptionResponse exceptionResponse = ExceptionResponse.of(HttpStatus.UNAUTHORIZED, "UNAUTHORIZED", Map.of("exception", "Registration or Login required"), httpServletRequest);
        httpServletResponse.getWriter().write(objectMapper.writeValueAsString(exceptionResponse));

    }

}
