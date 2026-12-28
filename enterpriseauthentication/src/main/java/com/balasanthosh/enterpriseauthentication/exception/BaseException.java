package com.balasanthosh.enterpriseauthentication.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.util.Map;

@Getter
public class BaseException extends RuntimeException {
    private final HttpStatus status;
    private final String errorCode;
    private final Map<?, ?> exceptions;

    public BaseException(HttpStatus status, String errorCode, Map<?, ?> exceptions) {
        super("Error Occurred");
        this.status = status;
        this.errorCode = errorCode;
        this.exceptions = exceptions;
    }

}
