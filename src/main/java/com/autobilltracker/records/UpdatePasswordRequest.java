package com.autobilltracker.records;

public record UpdatePasswordRequest(
        String currentPassword,
        String newPassword,
        String confirmPassword
) {}
