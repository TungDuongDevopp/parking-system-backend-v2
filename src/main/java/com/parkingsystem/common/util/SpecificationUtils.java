package com.parkingsystem.common.util;

import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.util.function.Function;

public final class SpecificationUtils {

    private SpecificationUtils() {
    }

    /**
     * Builds an inclusive range specification for any {@link Comparable} field
     * (dates, times, integers, decimals, etc.).
     */
    public static <E, T extends Comparable<? super T>> Specification<E> between(
            String fieldName,
            T from,
            T to
    ) {
        return between(root -> root.get(fieldName), from, to);
    }

    /**
     * Builds an inclusive range specification from a custom path/expression provider
     * (useful for nested or joined attributes).
     */
    public static <E, T extends Comparable<? super T>> Specification<E> between(
            Function<Root<E>, Expression<T>> pathProvider,
            T from,
            T to
    ) {
        if (from == null && to == null) {
            return (root, query, cb) -> cb.conjunction();
        }
        return (root, query, cb) -> {
            Expression<T> path = pathProvider.apply(root);
            if (from != null && to != null) {
                return cb.between(path, from, to);
            }
            if (from != null) {
                return cb.greaterThanOrEqualTo(path, from);
            }
            return cb.lessThanOrEqualTo(path, to);
        };
    }
}
