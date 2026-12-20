package com.opeolluwa.openbank.customers.adapters;

import com.opeolluwa.openbank.customers.enums.AccountStatus;

public record FindCustomersRequestFilters(
        String name,
        String email,
        AccountStatus accountStatus
) {
}
