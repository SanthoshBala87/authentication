package com.balasanthosh.enterpriseauthentication.dto.authentication;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AccessAndRefreshToken {
    private String accessToken;
    private String refreshToken;

}
