package com.balasanthosh.enterpriseauthentication.security;

import com.balasanthosh.enterpriseauthentication.exception.BaseException;
import org.springframework.http.HttpStatus;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Map;

public final class HashingService {
    private HashingService() {
    }

    public static String sha256(String refreshToken) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA256");
            byte[] hash = messageDigest.digest(refreshToken.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new BaseException(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_SERVER_ERROR", Map.of("exception", "Something went wrong"));
        }
    }

}
