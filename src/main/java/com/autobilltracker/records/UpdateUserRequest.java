package com.autobilltracker.records;

public record UpdateUserRequest(
        Long id,
        String username,
        String timezone
) {
}
