package com.balasanthosh.enterpriseauthentication.utilities.mapper;

import com.balasanthosh.enterpriseauthentication.dto.authentication.user.UserResponse;
import com.balasanthosh.enterpriseauthentication.entity.User;

public final class UserMapper {
    private UserMapper() {
    }

    public static UserResponse toResponse(User user) {
        UserResponse userResponse = new UserResponse();
        userResponse.setName(user.getName());
        userResponse.setEmail(user.getEmail());
        return userResponse;
    }

}
