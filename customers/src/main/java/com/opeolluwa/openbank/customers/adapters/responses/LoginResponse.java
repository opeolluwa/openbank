package com.opeolluwa.openbank.customers.adapters.responses;

import com.opeolluwa.openbank.customers.enums.AccountStatus;

public record LoginResponse(String identifier, String email, AccountStatus accountStatus) {
}
