package com.opeolluwa.openbank.customers.adapters.responses;

import com.opeolluwa.openbank.customers.entities.Customer;

public record CustomerResponse(
        String identifier,
        String firstName,
        String middleName,
        String lastName,
        String email
) {
    public static CustomerResponse from(Customer customer) {
        return new CustomerResponse(
                customer.getIdentifier(),
                customer.getFirstName(),
                customer.getMiddleName(),
                customer.getLastName(),
                customer.getEmail()
        );
    }

}
