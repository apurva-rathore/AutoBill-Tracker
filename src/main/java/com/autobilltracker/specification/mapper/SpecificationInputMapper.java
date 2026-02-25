package com.autobilltracker.specification.mapper;

import com.autobilltracker.enums.Operator;
import com.autobilltracker.records.Filter;
import com.autobilltracker.records.SearchCriteria;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;

import static com.autobilltracker.constants.ABTMessage.*;

@Component
public class SpecificationInputMapper {

    /**************************************************************************************************************/
    public List<SearchCriteria> map(List<Filter> filters,Long userId){
        return filters==null || filters.isEmpty()
                ?List.of()
                :filters.stream().map(this::toCriteria).toList();
    }
    /**************************************************************************************************************/
    private SearchCriteria toCriteria(Filter filter) {
        validate(filter);
        return new SearchCriteria(
                filter.field(),
                filter.operator(),
                normalizeValue(filter.operator(), filter.value())
        );
    }
    /**************************************************************************************************************/
    private void validate(Filter filter) {
        require(filter.field() != null && !filter.field().isBlank(), FILTER_FIELD_CANNOT_BE_EMPTY);
        require(filter.operator() != null, OPERATOR_REQ);
        require(filter.value() != null, FILTER_VALUE_IS_REQUIRED);
    }

    private void require(boolean condition, String message) {
        if (!condition) {
            throw new IllegalArgumentException(message);
        }
    }
    /**************************************************************************************************************/
    private Object normalizeValue(Operator operator, Object value) {
        return operator == Operator.BETWEEN
                ? (value instanceof List<?> l && l.size() == 2 ? value
                : fail(BETWEEN_OPTR_REQ_EXTLY_TWO_VALUES))
                : operator == Operator.IN
                ? (value instanceof Collection<?> ? value
                : fail(IN_OPTR_REQ_A_COLLECTION))
                : value;
    }

    private Object fail(String msg) {
        throw new IllegalArgumentException(msg);
    }
    /**************************************************************************************************************/
}
