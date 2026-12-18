package com.opeolluwa.openbank.customers.adapters;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@Data
@RequiredArgsConstructor
public class LoginRequest {
    @NotEmpty(message="email cannot be empty")
    private String email;

    @NotEmpty(message = "password is required")
    private String password;
}
