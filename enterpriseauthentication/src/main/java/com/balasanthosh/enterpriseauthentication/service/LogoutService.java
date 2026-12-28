package com.balasanthosh.enterpriseauthentication.service;

import jakarta.servlet.http.HttpServletRequest;

public interface LogoutService {
    void logout(HttpServletRequest httpServletRequest, String rawRefreshToken);
}
