package com.balasanthosh.enterpriseauthentication.utilities.mapper;

import com.balasanthosh.enterpriseauthentication.dto.authentication.login.LoginResponse;

public final class LoginMapper {
    private LoginMapper() {
    }

    public static LoginResponse toResponse(String accessToken) {
        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setAccessToken(accessToken);
        return loginResponse;
    }

}
