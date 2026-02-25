package com.autobilltracker.records;

public record CreateUserRequest(
        String email,
        String username,
        String passowrd,
        String timezone
) {
}
