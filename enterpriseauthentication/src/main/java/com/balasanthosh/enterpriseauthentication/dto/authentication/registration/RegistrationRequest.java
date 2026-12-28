package com.balasanthosh.enterpriseauthentication.dto.authentication.registration;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class RegistrationRequest {
    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 50, message = "Name must be 3-50 characters")
    @Pattern(regexp = "^[A-Za-z\\.\\-\\_\\s]{3,50}$", message = "Enter a valid name ( e.g. ( Balasanthosh ))")
    private String name;

    @NotBlank(message="Email is required")
    @Size(min=5,max=100,message="Email must be 5-100 characters")
    @Pattern(regexp="^[A-Za-z][A-Za-z0-9\\.\\_\\-]*@[A-Za-z0-9\\.\\_\\-]{2,25}\\.[A-Za-z]{2,15}$",message="Enter a valid email ( e.g. ( balasanthosh@fmail.com ))")
    private String email;

    @NotBlank(message="Password is required")
    @Size(min=8,max=16,message="Password must be 8-16 characters")
    @Pattern(regexp="^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[!@#$%^&*()_+])[A-Za-z0-9!@#$%^&*()_+]{8,16}$",message="Password must contain at least 1 uppercase, 1 lowercase, 1 digit, 1 special character")
    private String password;

}
