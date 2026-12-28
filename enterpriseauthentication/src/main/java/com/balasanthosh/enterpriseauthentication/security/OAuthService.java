package com.balasanthosh.enterpriseauthentication.security;

import com.balasanthosh.enterpriseauthentication.entity.User;
import com.balasanthosh.enterpriseauthentication.repository.UserRepository;
import com.balasanthosh.enterpriseauthentication.utilities.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OAuthService {
    private final UserRepository userRepository;

    public User processOAuthUser(String name, String email) {
        return userRepository.findByEmail(email).orElseGet(() -> {
            User user = new User();
            user.setName(name);
            user.setEmail(email.trim().toLowerCase());
            user.setPassword(null);
            user.setRole(Role.USER);
            userRepository.save(user);
            return user;
        });

    }

}
