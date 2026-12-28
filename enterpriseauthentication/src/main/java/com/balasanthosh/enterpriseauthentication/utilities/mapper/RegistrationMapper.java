package com.balasanthosh.enterpriseauthentication.utilities.mapper;

import com.balasanthosh.enterpriseauthentication.dto.authentication.registration.RegistrationRequest;
import com.balasanthosh.enterpriseauthentication.dto.authentication.registration.RegistrationResponse;
import com.balasanthosh.enterpriseauthentication.entity.User;

public final class RegistrationMapper {
    private RegistrationMapper() {
    }

    public static User toEntity(RegistrationRequest registrationRequest) {
        User user = new User();
        user.setName(registrationRequest.getName().trim());
        user.setEmail(registrationRequest.getEmail().trim().toLowerCase());
        user.setPassword(registrationRequest.getPassword());
        return user;
    }

    public static RegistrationResponse toResponse(String accessToken) {
        RegistrationResponse registrationResponse = new RegistrationResponse();
        registrationResponse.setAccessToken(accessToken);
        return registrationResponse;
    }

}
