package com.autobilltracker.exceptions.custom;

public class InvalidSubscriptionRequestException extends RuntimeException {
    public InvalidSubscriptionRequestException(String message) {
        super(message);
    }
}
