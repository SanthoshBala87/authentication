package com.balasanthosh.enterpriseauthentication.exception;

import org.springframework.http.HttpStatus;

import java.util.Map;

public class DuplicateResourceException extends BaseException {
    public DuplicateResourceException(String message) {
        super(HttpStatus.CONFLICT, "CONFLICT", Map.of("exception", message));
    }

}
