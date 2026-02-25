package com.autobilltracker.records;

public record Meta(
        int page,
        int size,
        long totalElements,
        int totalPages
) {
}
