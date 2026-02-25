package com.autobilltracker.util;

import com.autobilltracker.enums.BillingCycle;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

public class AutoBillTrackerUtil {
    /********************************************************************************************************************/
    private String resolveMessage(String template, String subscriptionName, LocalDate billingDate) {

        return template
                .replace("{SUBSCRIPTION_NAME}", subscriptionName)
                .replace("{BILLING_DATE}", billingDate.toString());
    }

    /********************************************************************************************************************/
    public LocalDate calNextBillingDate(BillingCycle cycle, LocalDate startDate){
        return switch (cycle){
            case DAILY -> startDate.plusDays(1);
            case WEEKLY -> startDate.plusWeeks(1);
            case MONTHLY -> startDate.plusMonths(1);
            case QUARTERLY -> startDate.plusMonths(3);
            case YEARLY -> startDate.plusYears(1);
            default -> throw new IllegalArgumentException("Something went wrong");
        };
    }
    /********************************************************************************************************************/
    public Long convertDateToEpooch(LocalDate date, String timeZone){
        return  date.atStartOfDay( ZoneId.of(timeZone))
                .toInstant()
                .toEpochMilli();
    }
    /********************************************************************************************************************/
    public LocalDate resolveStartDate(LocalDate startDate, String timezone) {
        return startDate != null
                ? startDate
                : LocalDate.now(ZoneId.of(timezone));
    }
    /********************************************************************************************************************/
    public LocalDate convertEpoochToDate(Long dateInEpooch, String timeZone){
        return  Instant.ofEpochMilli(dateInEpooch)
                .atZone(ZoneId.of(timeZone))
                .toLocalDate();
    }
    /********************************************************************************************************************/

}
