package com.opeolluwa.openbank.customers.services;

import com.opeolluwa.openbank.customers.adapters.LoginRequest;
import com.opeolluwa.openbank.customers.adapters.LoginResponse;
import com.opeolluwa.openbank.customers.adapters.SignupRequest;
import com.opeolluwa.openbank.customers.adapters.SignupResponse;
import com.opeolluwa.openbank.customers.entities.Customer;
import com.opeolluwa.openbank.customers.repositories.CustomersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final CustomersRepository customersRepository;
    private final PasswordEncoder passwordEncoder;

    public SignupResponse signup(SignupRequest request) {
        if (customersRepository.findByEmail(request.email()) != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
        }

        Customer customer = new Customer(request, passwordEncoder.encode(request.password()));
        Customer saved = customersRepository.save(customer);

        return new SignupResponse(saved.getIdentifier(), saved.getEmail(), saved.getAccountStatus());
    }

    public LoginResponse login(LoginRequest request) {
        Customer customer = customersRepository.findByEmail(request.email());

        if (customer == null || !passwordEncoder.matches(request.password(), customer.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }

        return new LoginResponse(customer.getIdentifier(), customer.getEmail(), customer.getAccountStatus());
    }
}
