package com.opeolluwa.openbank.customers.repositories;

import com.opeolluwa.openbank.customers.adapters.requests.FindCustomersRequestFilters;
import com.opeolluwa.openbank.customers.entities.Customer;
import org.springframework.data.jpa.domain.Specification;

public final class CustomerSpecifications {

    private CustomerSpecifications() {
    }

    public static Specification<Customer> from(FindCustomersRequestFilters filters) {
        return Specification.where(nameContains(filters.name()))
                .and(emailContains(filters.email()))
                .and(accountStatusIs(filters.accountStatus()));
    }

    private static Specification<Customer> nameContains(String name) {
        if (name == null || name.isBlank()) {
            return null;
        }
        String pattern = "%" + name.trim().toLowerCase() + "%";
        return (root, query, cb) -> cb.like(
                cb.lower(cb.concat(cb.concat(root.get("firstName"), " "), root.get("lastName"))),
                pattern
        );
    }

    private static Specification<Customer> emailContains(String email) {
        if (email == null || email.isBlank()) {
            return null;
        }
        String pattern = "%" + email.trim().toLowerCase() + "%";
        return (root, query, cb) -> cb.like(cb.lower(root.get("email")), pattern);
    }

    private static Specification<Customer> accountStatusIs(com.opeolluwa.openbank.customers.enums.AccountStatus status) {
        if (status == null) {
            return null;
        }
        return (root, query, cb) -> cb.equal(root.get("accountStatus"), status);
    }
}
