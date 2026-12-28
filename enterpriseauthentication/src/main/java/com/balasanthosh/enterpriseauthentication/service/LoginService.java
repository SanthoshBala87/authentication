package com.balasanthosh.enterpriseauthentication.service;

import com.balasanthosh.enterpriseauthentication.dto.authentication.AccessAndRefreshToken;
import com.balasanthosh.enterpriseauthentication.dto.authentication.login.LoginRequest;

public interface LoginService {
    AccessAndRefreshToken login(LoginRequest loginRequest);
}
