package com.autobilltracker.records;

import com.autobilltracker.enums.BillingCycle;

import java.time.LocalDate;

public record UpdateSubscriptionRequest(
        Long subscriptionId,
        String name,
        String category,
        Double amount,
        String currency,
        BillingCycle billingCycle,
        LocalDate startDate,
        String notes,
        Boolean isNotificationEnabled
) {
}
