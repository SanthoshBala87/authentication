package com.balasanthosh.enterpriseauthentication.service;

import com.balasanthosh.enterpriseauthentication.dto.authentication.AccessAndRefreshToken;
import com.balasanthosh.enterpriseauthentication.dto.authentication.registration.RegistrationRequest;

public interface RegistrationService {
    AccessAndRefreshToken registration(RegistrationRequest registrationRequest);

}
