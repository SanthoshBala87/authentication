package com.balasanthosh.enterpriseauthentication.service.implementation;

import com.balasanthosh.enterpriseauthentication.dto.authentication.user.UserResponse;
import com.balasanthosh.enterpriseauthentication.entity.User;
import com.balasanthosh.enterpriseauthentication.exception.ResourceNotFoundException;
import com.balasanthosh.enterpriseauthentication.repository.UserRepository;
import com.balasanthosh.enterpriseauthentication.security.JwtAuthenticationService;
import com.balasanthosh.enterpriseauthentication.service.UserService;
import com.balasanthosh.enterpriseauthentication.utilities.Validation;
import com.balasanthosh.enterpriseauthentication.utilities.mapper.UserMapper;
import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImplementation implements UserService {
    private final JwtAuthenticationService jwtAuthenticationService;
    private final UserRepository userRepository;

    @Override
    public UserResponse profile(String accessToken) {
        Validation.validateString(accessToken);
        String jwtAccessToken = accessToken.substring(7);
        Claims claims = jwtAuthenticationService.extractAndValidateClaims(jwtAccessToken);
        String email = jwtAuthenticationService.extractEmail(claims);
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("No user found"));
        return UserMapper.toResponse(user);
    }
}
