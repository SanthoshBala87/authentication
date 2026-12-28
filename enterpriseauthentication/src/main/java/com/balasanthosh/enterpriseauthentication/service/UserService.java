package com.balasanthosh.enterpriseauthentication.service;

import com.balasanthosh.enterpriseauthentication.dto.authentication.user.UserResponse;

public interface UserService {
    UserResponse profile(String accessToken);
}
