package com.opeolluwa.openbank.customers.adapters.responses;

import com.opeolluwa.openbank.customers.adapters.requests.PaginationParams;

public record PaginatedResponse<T>(
        T data,
        PaginationParams paginationParams,
        int totalPages,
        int totalItems
) {
}
