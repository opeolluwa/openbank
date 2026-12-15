package com.opeolluwa.openbank.customers.repositories;

import com.opeolluwa.openbank.customers.entities.Customer;
import org.springframework.data.repository.CrudRepository;

public interface CustomersRepository extends CrudRepository<Customer, String> {

    Customer findByEmail(String email);
    Customer findByIdentifier(String id);
}
