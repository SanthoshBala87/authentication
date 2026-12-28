package com.balasanthosh.enterpriseauthentication.dto.authentication.user;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonPropertyOrder({"id","name","email","role","accessToken"})
public class UserResponse {
    private String name;
    private String email;

}
