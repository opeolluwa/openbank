package com.opeolluwa.openbank.customers.adapters;

import lombok.Getter;

@Getter
public class CreateCustomerRequest {
    public String firstName;
    public String middleName;
    public String lastName;
    public String email;
    public String password;

    public CreateCustomerRequest(String firstName, String lastName, String email, String password) {
        this.email = email.trim().toLowerCase();
        this.firstName = firstName.trim();
        this.lastName = lastName.trim();
        this.password = password.trim();
    }

}
