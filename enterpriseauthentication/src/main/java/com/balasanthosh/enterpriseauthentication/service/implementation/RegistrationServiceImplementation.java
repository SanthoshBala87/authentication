package com.balasanthosh.enterpriseauthentication.service.implementation;

import com.balasanthosh.enterpriseauthentication.dto.authentication.AccessAndRefreshToken;
import com.balasanthosh.enterpriseauthentication.dto.authentication.registration.RegistrationRequest;
import com.balasanthosh.enterpriseauthentication.entity.User;
import com.balasanthosh.enterpriseauthentication.exception.DuplicateResourceException;
import com.balasanthosh.enterpriseauthentication.repository.UserRepository;
import com.balasanthosh.enterpriseauthentication.security.JwtAuthenticationService;
import com.balasanthosh.enterpriseauthentication.service.RefreshTokenService;
import com.balasanthosh.enterpriseauthentication.service.RegistrationService;
import com.balasanthosh.enterpriseauthentication.utilities.Validation;
import com.balasanthosh.enterpriseauthentication.utilities.mapper.AccessAndRefreshTokenMapper;
import com.balasanthosh.enterpriseauthentication.utilities.mapper.RegistrationMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegistrationServiceImplementation implements RegistrationService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtAuthenticationService jwtAuthenticationService;
    private final RefreshTokenService refreshTokenService;

    @Override
    public AccessAndRefreshToken registration(RegistrationRequest registrationRequest) {
        Validation.isNull(registrationRequest);
        User user = RegistrationMapper.toEntity(registrationRequest);
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new DuplicateResourceException("User already exists");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        String accessToken = jwtAuthenticationService.generateAccessToken(user);
        String refreshToken = refreshTokenService.generateRefreshToken(user);
        return AccessAndRefreshTokenMapper.toAssign(accessToken,refreshToken);
    }

}
