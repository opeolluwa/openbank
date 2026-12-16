package com.opeolluwa.openbank.customers.entities;


import com.github.f4b6a3.ulid.UlidCreator;
import com.opeolluwa.openbank.customers.adapters.CreateCustomerRequest;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDate;
import java.util.Date;

//@Entity
public class Customer {
    @Id
    private String identifier;

    private String firstName;
    private String middleName;
    private String lastName;
    private String email;
    private LocalDate createdAt;
    private Date updatedAt;

    protected Customer() {
    }

    public Customer(CreateCustomerRequest req) {
        this.firstName = req.getFirstName();
        this.middleName = req.getMiddleName();
        this.lastName = req.getLastName();
        this.email = req.getEmail();
        this.identifier = String.valueOf(UlidCreator.getUlid());
        this.createdAt = LocalDate.now();
    }
}
