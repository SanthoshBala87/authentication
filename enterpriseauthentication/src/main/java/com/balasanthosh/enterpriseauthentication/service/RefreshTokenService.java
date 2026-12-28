package com.balasanthosh.enterpriseauthentication.service;

import com.balasanthosh.enterpriseauthentication.entity.RefreshToken;
import com.balasanthosh.enterpriseauthentication.entity.User;

public interface RefreshTokenService {
    String generateRefreshToken(User user);

    RefreshToken validateRefreshToken(String rawRefreshToken);

    RefreshToken revokeRefreshToken(String rawRefreshToken);
}
