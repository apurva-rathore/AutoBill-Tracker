package com.autobilltracker.records;

import org.springframework.data.domain.Sort;

import java.util.List;

public record SearchRequest(
        List<Filter> filterList,
        int currentPage,
        int size,
        String sortBy,
        Sort.Direction direction
 ) {
}
