package com.autobilltracker.records;

import com.autobilltracker.enums.Operator;

public record SearchCriteria(
        String field,
        Operator operator,
        Object value
) {}
