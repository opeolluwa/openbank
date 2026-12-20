package com.opeolluwa.openbank.customers.adapters;

import com.opeolluwa.openbank.customers.enums.AccountStatus;

public record SignupResponse(String identifier, String email, AccountStatus accountStatus) {
}
