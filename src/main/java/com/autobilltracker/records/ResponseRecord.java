package com.autobilltracker.records;

import java.time.LocalDateTime;

public record ResponseRecord<T>(
         Integer responseCode,
         String message,
         T data,
         Meta meta,
         LocalDateTime timestamp
) {
}
