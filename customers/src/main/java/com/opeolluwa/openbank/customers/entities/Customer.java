package com.opeolluwa.openbank.customers.entities;

import com.github.f4b6a3.ulid.UlidCreator;
import com.opeolluwa.openbank.customers.adapters.SignupRequest;
import com.opeolluwa.openbank.customers.enums.AccountStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;

@Entity
@Table(name = "customers")
@Getter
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

    @Column(name = "password", nullable = false)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "account_status", columnDefinition = "account_status", nullable = false)
    private AccountStatus accountStatus = AccountStatus.UNVERIFIED;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

    protected Customer() {
    }

    public Customer(SignupRequest req, String passwordHash) {
        this.firstName = req.firstName();
        this.middleName = req.middleName();
        this.lastName = req.lastName();
        this.email = req.email();
        this.passwordHash = passwordHash;
        this.accountStatus = AccountStatus.UNVERIFIED;
        this.identifier = UlidCreator.getUlid().toString();
        this.createdAt = OffsetDateTime.now();
    }

}
