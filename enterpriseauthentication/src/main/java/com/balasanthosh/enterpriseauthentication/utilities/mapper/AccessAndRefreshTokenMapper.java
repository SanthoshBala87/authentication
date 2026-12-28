package com.balasanthosh.enterpriseauthentication.utilities.mapper;

import com.balasanthosh.enterpriseauthentication.dto.authentication.AccessAndRefreshToken;

public final class AccessAndRefreshTokenMapper {
    private AccessAndRefreshTokenMapper() {
    }

    public static AccessAndRefreshToken toAssign(String accessToken, String refreshToken) {
        AccessAndRefreshToken accessAbdRefreshToken = new AccessAndRefreshToken();
        accessAbdRefreshToken.setAccessToken(accessToken);
        accessAbdRefreshToken.setRefreshToken(refreshToken);
        return accessAbdRefreshToken;
    }

}
