package com.opeolluwa.openbank.customers.entities;

import com.github.f4b6a3.ulid.UlidCreator;
import com.opeolluwa.openbank.customers.adapters.CreateCustomerRequest;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.OffsetDateTime;

@Entity
@Table(name = "customers")
public class  Customer {
    @Id
    @Column(columnDefinition = "bpchar(26)", nullable = false)
    private String identifier;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "middle_name")
    private String middleName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

    protected Customer() {
    }

    public Customer(CreateCustomerRequest req) {
        this.firstName = req.getFirstName();
        this.middleName = req.getMiddleName();
        this.lastName = req.getLastName();
        this.email = req.getEmail();
        this.identifier = UlidCreator.getUlid().toString();
        this.createdAt = OffsetDateTime.now();
    }

    public String getIdentifier() {
        return identifier;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }
}
