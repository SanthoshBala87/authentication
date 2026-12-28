package com.balasanthosh.enterpriseauthentication.service.implementation;

import com.balasanthosh.enterpriseauthentication.dto.authentication.AccessAndRefreshToken;
import com.balasanthosh.enterpriseauthentication.dto.authentication.login.LoginRequest;
import com.balasanthosh.enterpriseauthentication.entity.User;
import com.balasanthosh.enterpriseauthentication.repository.UserRepository;
import com.balasanthosh.enterpriseauthentication.security.JwtAuthenticationService;
import com.balasanthosh.enterpriseauthentication.service.LoginService;
import com.balasanthosh.enterpriseauthentication.service.RefreshTokenService;
import com.balasanthosh.enterpriseauthentication.utilities.Validation;
import com.balasanthosh.enterpriseauthentication.utilities.mapper.AccessAndRefreshTokenMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginServiceImplementation implements LoginService {
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtAuthenticationService jwtAuthenticationService;
    private final RefreshTokenService refreshTokenService;

    @Override
    public AccessAndRefreshToken login(LoginRequest loginRequest) {
        Validation.isNull(loginRequest);
        Validation.validateString(loginRequest.getEmail());
        Validation.validateString(loginRequest.getPassword());
        String email = loginRequest.getEmail().trim().toLowerCase();
        String password = loginRequest.getPassword();
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
        User user = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found"));
        String accessToken = jwtAuthenticationService.generateAccessToken(user);
        String refreshToken = refreshTokenService.generateRefreshToken(user);
        return AccessAndRefreshTokenMapper.toAssign(accessToken, refreshToken);
    }

}
