package com.opeolluwa.openbank.customers.repositories;

import com.opeolluwa.openbank.customers.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CustomersRepository extends JpaRepository<Customer, String>, JpaSpecificationExecutor<Customer> {

    Customer findByEmail(String email);

    Customer findByIdentifier(String identifier);
}
