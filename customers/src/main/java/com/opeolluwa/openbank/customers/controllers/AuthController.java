package com.opeolluwa.openbank.customers.controllers;

import com.opeolluwa.openbank.customers.adapters.LoginRequest;
import com.opeolluwa.openbank.customers.adapters.LoginResponse;
import com.opeolluwa.openbank.customers.adapters.SignupRequest;
import com.opeolluwa.openbank.customers.adapters.SignupResponse;
import com.opeolluwa.openbank.customers.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public SignupResponse createAccount(@Valid @RequestBody SignupRequest signupRequest) {
        return authService.signup(signupRequest);
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest loginRequest) {
        return authService.login(loginRequest);
    }
}
