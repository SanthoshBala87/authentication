package com.balasanthosh.enterpriseauthentication.dto.authentication.login;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class LoginRequest {
    @NotBlank(message = "Email is required")
    @Size(min = 3, max = 50, message = "Email must be 3-50 characters")
    @Pattern(regexp = "^[A-Za-z][A-Za-z0-9\\.\\-\\_]*@[A-Za-z0-9\\.\\-\\_]{2,25}\\.[A-Za-z]{2,15}$", message = "Enter a valid email ( e.g. ( balasanthosh@fmail.com ))")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 16, message = "Password must be 8-16 characters")
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[!@#$%^&*()_+])[A-Za-z0-9!@#$%^&*()_+]{8,16}$", message = "Password must contain at least 1 uppercase, 1 lowercase, 1 digit, 1 special character")
    private String password;

}
