package com.balasanthosh.enterpriseauthentication.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ExceptionResponse> handleMalformedBody(HttpMessageNotReadableException httpMessageNotReadableException, HttpServletRequest httpServletRequest) {
        ExceptionResponse exceptionResponse = ExceptionResponse.of(HttpStatus.BAD_REQUEST, "BAD_REQUEST", Map.of("exception", "Enter a valid details"), httpServletRequest);
//        System.out.println("\n\n$HttpMessageNotReadableException : " + httpMessageNotReadableException.getMessage() + "\n\n");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exceptionResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponse> handleValidation(MethodArgumentNotValidException methodArgumentNotValidException, HttpServletRequest httpServletRequest) {
        Map<String, List<String>> exceptions = new LinkedHashMap<>();
        methodArgumentNotValidException.getBindingResult().getFieldErrors().forEach((error) -> {
            exceptions.computeIfAbsent(error.getField(), (key) -> new ArrayList<>()).add(error.getDefaultMessage());
        });
        ExceptionResponse exceptionResponse = ExceptionResponse.of(HttpStatus.BAD_REQUEST, "BAD_REQUEST", exceptions, httpServletRequest);
//        System.out.println("\n\n$MethodArgumentNotValidException : " + methodArgumentNotValidException.getMessage() + "\n\n");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exceptionResponse);
    }

    @ExceptionHandler(BaseException.class)
    public ResponseEntity<ExceptionResponse> handleCustom(BaseException baseException, HttpServletRequest httpServletRequest) {
        ExceptionResponse exceptionResponse = ExceptionResponse.of(baseException.getStatus(), baseException.getErrorCode(), baseException.getExceptions(), httpServletRequest);
        return ResponseEntity.status(exceptionResponse.getStatus()).body(exceptionResponse);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ExceptionResponse> handleConstraintViolation(DataIntegrityViolationException dataIntegrityViolationException, HttpServletRequest httpServletRequest) {
        ExceptionResponse exceptionResponse = ExceptionResponse.of(HttpStatus.CONFLICT, "INTERNAL_SERVER_ERROR", Map.of("exception", "Duplicate resource found"), httpServletRequest);
//        System.out.println("\n\n$DataIntegrityViolationException : " + dataIntegrityViolationException.getMessage() + "\n\n");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(exceptionResponse);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ExceptionResponse> handleBadCredentials(BadCredentialsException badCredentialsException, HttpServletRequest httpServletRequest) {
        ExceptionResponse exceptionResponse = ExceptionResponse.of(HttpStatus.UNAUTHORIZED, "UNAUTHORIZED", Map.of("exception", "Wrong email or password"), httpServletRequest);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(exceptionResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleGeneric(Exception exception, HttpServletRequest httpServletRequest) {
        ExceptionResponse exceptionResponse = ExceptionResponse.of(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_SERVER_ERROR", Map.of("exception", "Something went wrong"), httpServletRequest);
//        System.out.println("\n\n " + exception.getClass().getSimpleName() + " : " + exception.getMessage() + "\n\n");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(exceptionResponse);
    }

}
