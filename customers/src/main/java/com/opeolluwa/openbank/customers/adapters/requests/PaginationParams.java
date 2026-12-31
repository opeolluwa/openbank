package com.opeolluwa.openbank.customers.adapters.requests;

public record PaginationParams(int pageSize, int page) {

    public PaginationParams {
        page = Math.max(page, 1);
        pageSize = Math.max(pageSize, 1);
    }
}
