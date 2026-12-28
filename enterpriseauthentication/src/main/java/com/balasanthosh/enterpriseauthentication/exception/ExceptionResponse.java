package com.balasanthosh.enterpriseauthentication.exception;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.time.Instant;
import java.util.Map;

@Getter
@Setter
@JsonPropertyOrder({"timestamp", "status", "errorCode", "message", "path"})
public class ExceptionResponse {
    private Instant timestamp;
    private HttpStatus status;
    private String errorCode;
    private Map<?, ?> message;
    private String path;

    public static ExceptionResponse of(HttpStatus status, String errorCode, Map<?, ?> message, HttpServletRequest httpServletRequest) {
        ExceptionResponse exceptionResponse = new ExceptionResponse();
        exceptionResponse.setTimestamp(Instant.now());
        exceptionResponse.setStatus(status);
        exceptionResponse.setErrorCode(errorCode);
        exceptionResponse.setMessage(message);
        exceptionResponse.setPath(httpServletRequest.getRequestURI());
        return exceptionResponse;
    }

}
