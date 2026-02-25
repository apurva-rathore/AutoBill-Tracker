package com.autobilltracker.specification.builder;

import com.autobilltracker.enums.Operator;
import com.autobilltracker.specification.mapper.SpecificationInputMapper;
import com.autobilltracker.records.Filter;
import com.autobilltracker.records.SearchCriteria;
import com.autobilltracker.specification.GenericSpecificationBuilder;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SpecificationBuilder {
    private final SpecificationInputMapper mapper;

    public SpecificationBuilder(SpecificationInputMapper mapper) {
        this.mapper = mapper;
    }


    public <T> Specification<T> build(List<Filter> filters,String role,Long userId) {
        List<SearchCriteria> criteria = mapper.map(filters,userId);
        if ("USER".equalsIgnoreCase(role)) {
            criteria.removeIf(c -> c.field().equals("userId"));
            criteria.add(new SearchCriteria("userId", Operator.EQ,userId));
        }
        return new GenericSpecificationBuilder<>(criteria);
    }

}
