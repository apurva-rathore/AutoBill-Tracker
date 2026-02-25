package com.autobilltracker.records;

import com.autobilltracker.enums.Operator;

public record Filter(
        String field,
        Operator operator,
        Object value
) {
}
