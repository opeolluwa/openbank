package com.opeolluwa.openbank.customers.controllers;

import com.opeolluwa.openbank.customers.adapters.requests.FindCustomersRequestFilters;
import com.opeolluwa.openbank.customers.adapters.requests.PaginationParams;
import com.opeolluwa.openbank.customers.adapters.responses.CustomerResponse;
import com.opeolluwa.openbank.customers.adapters.responses.PaginatedResponse;
import com.opeolluwa.openbank.customers.services.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/admin")
@RestController
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/customers")
    public PaginatedResponse<List<CustomerResponse>> findAllCustomers(
            @ModelAttribute FindCustomersRequestFilters filters,
            @ModelAttribute PaginationParams paginationParams) {
        return adminService.findAll(filters, paginationParams);
    }
}
