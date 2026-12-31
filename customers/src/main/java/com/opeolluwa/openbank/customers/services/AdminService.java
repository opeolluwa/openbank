package com.opeolluwa.openbank.customers.services;

import com.opeolluwa.openbank.customers.adapters.requests.FindCustomersRequestFilters;
import com.opeolluwa.openbank.customers.adapters.requests.PaginationParams;
import com.opeolluwa.openbank.customers.adapters.responses.CustomerResponse;
import com.opeolluwa.openbank.customers.adapters.responses.PaginatedResponse;
import com.opeolluwa.openbank.customers.entities.Customer;
import com.opeolluwa.openbank.customers.repositories.CustomerSpecifications;
import com.opeolluwa.openbank.customers.repositories.CustomersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final CustomersRepository customersRepository;

    public PaginatedResponse<List<CustomerResponse>> findAll(FindCustomersRequestFilters filters, PaginationParams paginationParams) {
        Pageable pageable = PageRequest.of(paginationParams.page() - 1, paginationParams.pageSize());
        Specification<Customer> spec = CustomerSpecifications.from(filters);

        Page<Customer> page = customersRepository.findAll(spec, pageable);
        List<CustomerResponse> data = page.getContent().stream().map(CustomerResponse::from).toList();

        return new PaginatedResponse<>(data, paginationParams, page.getTotalPages(), (int) page.getTotalElements());
    }
}
