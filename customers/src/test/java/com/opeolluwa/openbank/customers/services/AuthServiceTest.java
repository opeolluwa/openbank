package com.opeolluwa.openbank.customers.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.opeolluwa.openbank.customers.adapters.requests.LoginRequest;
import com.opeolluwa.openbank.customers.adapters.requests.PasswordResetRequest;
import com.opeolluwa.openbank.customers.adapters.requests.SignupRequest;
import com.opeolluwa.openbank.customers.adapters.responses.LoginResponse;
import com.opeolluwa.openbank.customers.adapters.responses.SignupResponse;
import com.opeolluwa.openbank.customers.entities.Customer;
import com.opeolluwa.openbank.customers.enums.AccountStatus;
import com.opeolluwa.openbank.customers.repositories.CustomersRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Mock
    private CustomersRepository customersRepository;

    @Mock
    private KafkaTemplate<String, String> kafkaTemplate;

    private AuthService authService;

    @BeforeEach
    void setUp() {
        authService = new AuthService(customersRepository, passwordEncoder, kafkaTemplate, objectMapper);
        ReflectionTestUtils.setField(authService, "verifyAccountEmailTopic", "verify-account-email");
        ReflectionTestUtils.setField(authService, "authorizePasswordResetTopic", "authorize-password-reset");
    }

    @Test
    void signupSavesCustomerWithHashedPassword() {
        SignupRequest request = signupRequest();
        when(customersRepository.save(any(Customer.class))).thenAnswer(invocation -> invocation.getArgument(0));

        SignupResponse response = authService.signup(request);

        assertEquals("ada@example.com", response.email());
        assertNotNull(response.identifier());
        assertEquals(AccountStatus.UNVERIFIED, response.accountStatus());
        ArgumentCaptor<Customer> captor = ArgumentCaptor.forClass(Customer.class);
        verify(customersRepository).save(captor.capture());
        assertNotEquals("password123", captor.getValue().getPasswordHash());
        assertTrue(passwordEncoder.matches("password123", captor.getValue().getPasswordHash()));
    }

    @Test
    void signupPublishesVerifyAccountEmailEvent() throws Exception {
        SignupRequest request = signupRequest();
        when(customersRepository.save(any(Customer.class))).thenAnswer(invocation -> invocation.getArgument(0));

        SignupResponse response = authService.signup(request);

        ArgumentCaptor<String> payload = ArgumentCaptor.forClass(String.class);
        verify(kafkaTemplate).send(eq("verify-account-email"), eq(response.identifier()), payload.capture());
        assertEquals(
                objectMapper.readTree("{\"firstName\":\"Ada\",\"lastName\":\"Lovelace\",\"email\":\"ada@example.com\"}"),
                objectMapper.readTree(payload.getValue())
        );
    }

    @Test
    void signupRejectsDuplicateEmail() {
        SignupRequest request = signupRequest();
        when(customersRepository.findByEmail(request.email())).thenReturn(new Customer(request, "hash"));

        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> authService.signup(request));

        assertEquals(409, exception.getStatusCode().value());
        verify(customersRepository, never()).save(any(Customer.class));
        verify(kafkaTemplate, never()).send(any(), any(), any());
    }

    @Test
    void authorizePasswordResetPublishesEvent() throws Exception {
        SignupRequest signup = signupRequest();
        Customer customer = new Customer(signup, "hash");
        when(customersRepository.findByEmail(signup.email())).thenReturn(customer);

        authService.authorizePasswordReset(new PasswordResetRequest(signup.email()));

        ArgumentCaptor<String> payload = ArgumentCaptor.forClass(String.class);
        verify(kafkaTemplate).send(eq("authorize-password-reset"), eq(customer.getIdentifier()), payload.capture());
        assertEquals(
                objectMapper.readTree("{\"firstName\":\"Ada\",\"lastName\":\"Lovelace\",\"email\":\"ada@example.com\"}"),
                objectMapper.readTree(payload.getValue())
        );
    }

    @Test
    void authorizePasswordResetRejectsUnknownEmail() {
        when(customersRepository.findByEmail("missing@example.com")).thenReturn(null);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> authService.authorizePasswordReset(new PasswordResetRequest("missing@example.com"))
        );

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        verify(kafkaTemplate, never()).send(any(), any(), any());
    }

    @Test
    void loginReturnsCustomerForValidCredentials() {
        SignupRequest request = signupRequest();
        Customer customer = new Customer(request, passwordEncoder.encode("password123"));
        when(customersRepository.findByEmail(request.email())).thenReturn(customer);

        LoginResponse response = authService.login(new LoginRequest(request.email(), "password123"));

        assertEquals(customer.getIdentifier(), response.identifier());
        assertEquals(request.email(), response.email());
        assertEquals(AccountStatus.UNVERIFIED, response.accountStatus());
    }

    @Test
    void loginRejectsInvalidPassword() {
        SignupRequest request = signupRequest();
        Customer customer = new Customer(request, passwordEncoder.encode("password123"));
        when(customersRepository.findByEmail(request.email())).thenReturn(customer);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> authService.login(new LoginRequest(request.email(), "wrong-password"))
        );

        assertEquals(401, exception.getStatusCode().value());
    }

    @Test
    void loginRejectsUnknownEmail() {
        LoginRequest request = new LoginRequest("missing@example.com", "password123");

        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> authService.login(request));

        assertEquals(401, exception.getStatusCode().value());
    }

    private SignupRequest signupRequest() {
        return new SignupRequest("Ada", null, "Lovelace", "ada@example.com", "password123");
    }
}
