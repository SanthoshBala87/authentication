package com.balasanthosh.enterpriseauthentication.exception;

import org.springframework.http.HttpStatus;

import java.util.Map;

public class InvalidDataException extends BaseException {
    public InvalidDataException(String message) {
        super(HttpStatus.BAD_REQUEST, "BAD_REQUEST", Map.of("exception", message));
    }

}
