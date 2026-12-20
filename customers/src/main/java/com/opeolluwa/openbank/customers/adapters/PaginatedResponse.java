package com.opeolluwa.openbank.customers.adapters;




public record PaginatedResponse<T>(
        T data,
        PaginationParams paginationParams,
        int totalPages,
        int totalItems
) {
}
