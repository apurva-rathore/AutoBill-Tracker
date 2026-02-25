package com.autobilltracker.records;

public record JwtRequest(
        String email,
        String password
) {
}
