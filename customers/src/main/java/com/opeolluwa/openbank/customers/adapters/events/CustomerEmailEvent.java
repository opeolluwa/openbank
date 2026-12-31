package com.opeolluwa.openbank.customers.adapters.events;

public record CustomerEmailEvent(
        String firstName,
        String lastName,
        String email
) {
}
