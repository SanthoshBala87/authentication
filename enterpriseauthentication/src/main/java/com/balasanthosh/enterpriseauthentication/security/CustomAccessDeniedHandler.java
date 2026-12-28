package com.balasanthosh.enterpriseauthentication.security;

import com.balasanthosh.enterpriseauthentication.exception.ExceptionResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class CustomAccessDeniedHandler implements AccessDeniedHandler {
    private final ObjectMapper objectMapper;

    public void handle(@NonNull HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, @NonNull AccessDeniedException accessDeniedException) throws IOException {
        httpServletResponse.setStatus(HttpStatus.FORBIDDEN.value());
        httpServletResponse.setContentType("application/json");
        ExceptionResponse exceptionResponse = ExceptionResponse.of(HttpStatus.FORBIDDEN, "FORBIDDEN", Map.of("exception", "Access denied"), httpServletRequest);
        httpServletResponse.getWriter().write(objectMapper.writeValueAsString(exceptionResponse));
    }

}