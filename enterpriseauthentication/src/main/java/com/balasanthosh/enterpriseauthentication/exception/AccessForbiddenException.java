package com.balasanthosh.enterpriseauthentication.exception;

import org.springframework.http.HttpStatus;

import java.util.Map;

public class AccessForbiddenException extends BaseException {
    public AccessForbiddenException(String message) {
        super(HttpStatus.FORBIDDEN, "FORBIDDEN", Map.of("exception", message));
    }

}
