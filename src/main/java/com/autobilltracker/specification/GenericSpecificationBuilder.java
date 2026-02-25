package com.autobilltracker.specification;

import com.autobilltracker.records.SearchCriteria;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class GenericSpecificationBuilder<T> implements Specification<T> {

    private final List<SearchCriteria> criteriaList;

    /**************************************************************************************************************/
    public GenericSpecificationBuilder(List<SearchCriteria> criteriaList) {
        this.criteriaList = criteriaList;
    }

    /**************************************************************************************************************/
    @Override
    public Predicate toPredicate(Root<T> root, CriteriaQuery<?> query, CriteriaBuilder cb) {
        List<Predicate> predicates = new ArrayList<>();
           criteriaList.forEach(
                   criteriaList->{
                       Path<?> path = root.get(criteriaList.field());
                       switch (criteriaList.operator()){
                           case EQ->
                               predicates.add(cb.equal(path,criteriaList.value()));
                           case LIKE ->
                               predicates.add(cb.like(
                                       cb.lower(path.as(String.class)),
                                       "%" + criteriaList.value().toString().toLowerCase() + "%"
                               ));
                           case IN ->
                               predicates.add(path.in((Collection<?>) criteriaList.value()));
                           case GT ->
                               predicates.add(cb.greaterThan(
                                       path.as(Comparable.class),
                                       (Comparable) criteriaList.value()
                               ));
                           case LT ->
                               predicates.add(cb.lessThan(
                                       path.as(Comparable.class),
                                       (Comparable) criteriaList.value()
                               ));
                           case BETWEEN ->
                               predicates.add(cb.between(
                                       path.as(Comparable.class),
                                       (Comparable) ((List<?>)criteriaList.value()).get(0),
                                       (Comparable) ((List<?>)criteriaList.value()).get(1)
                                       ));
                       }
                   }
           );
        return cb.and(predicates.toArray(new Predicate[0]));
    }

}
