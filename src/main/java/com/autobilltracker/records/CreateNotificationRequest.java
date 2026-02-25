package com.autobilltracker.records;

import jakarta.persistence.Column;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record CreateNotificationRequest(
        String message,
        LocalDate notificationDate,
        boolean sent
) {
}
