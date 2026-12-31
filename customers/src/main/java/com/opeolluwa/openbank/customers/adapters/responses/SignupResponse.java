package com.opeolluwa.openbank.customers.adapters.responses;

import com.opeolluwa.openbank.customers.enums.AccountStatus;

public record SignupResponse(String identifier, String email, AccountStatus accountStatus) {
}
