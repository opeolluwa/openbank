package com.opeolluwa.openbank.customers.controllers;

import com.opeolluwa.openbank.customers.adapters.requests.LoginRequest;
import com.opeolluwa.openbank.customers.adapters.requests.PasswordResetRequest;
import com.opeolluwa.openbank.customers.adapters.requests.SignupRequest;
import com.opeolluwa.openbank.customers.adapters.responses.LoginResponse;
import com.opeolluwa.openbank.customers.adapters.responses.SignupResponse;
import com.opeolluwa.openbank.customers.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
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

    @PostMapping("/password-reset/authorize")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void authorizePasswordReset(@Valid @RequestBody PasswordResetRequest request) {
        authService.authorizePasswordReset(request);
    }
}
