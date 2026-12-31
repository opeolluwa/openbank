package com.opeolluwa.openbank.customers.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.opeolluwa.openbank.customers.adapters.events.CustomerEmailEvent;
import com.opeolluwa.openbank.customers.adapters.requests.LoginRequest;
import com.opeolluwa.openbank.customers.adapters.requests.PasswordResetRequest;
import com.opeolluwa.openbank.customers.adapters.requests.SignupRequest;
import com.opeolluwa.openbank.customers.adapters.responses.LoginResponse;
import com.opeolluwa.openbank.customers.adapters.responses.SignupResponse;
import com.opeolluwa.openbank.customers.entities.Customer;
import com.opeolluwa.openbank.customers.repositories.CustomersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final CustomersRepository customersRepository;
    private final PasswordEncoder passwordEncoder;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    @Value("${kafka.topics.verify-account-email}")
    private String verifyAccountEmailTopic;

    @Value("${kafka.topics.authorize-password-reset}")
    private String authorizePasswordResetTopic;

    public SignupResponse signup(SignupRequest request) {
        if (customersRepository.findByEmail(request.email()) != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
        }

        Customer customer = new Customer(request, passwordEncoder.encode(request.password()));
        Customer saved = customersRepository.save(customer);

        publish(verifyAccountEmailTopic, saved);

        return new SignupResponse(saved.getIdentifier(), saved.getEmail(), saved.getAccountStatus());
    }

    public void authorizePasswordReset(PasswordResetRequest request) {
        Customer customer = customersRepository.findByEmail(request.email());
        if (customer == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Email not registered");
        }

        publish(authorizePasswordResetTopic, customer);
    }

    public LoginResponse login(LoginRequest request) {
        Customer customer = customersRepository.findByEmail(request.email());

        if (customer == null || !passwordEncoder.matches(request.password(), customer.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }

        return new LoginResponse(customer.getIdentifier(), customer.getEmail(), customer.getAccountStatus());
    }

    private void publish(String topic, Customer customer) {
        CustomerEmailEvent event = new CustomerEmailEvent(
                customer.getFirstName(), customer.getLastName(), customer.getEmail());
        try {
            kafkaTemplate.send(topic, customer.getIdentifier(), objectMapper.writeValueAsString(event));
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Failed to serialize customer email event", e);
        }
    }
}
