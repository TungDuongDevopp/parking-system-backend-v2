package com.parkingsystem.modules.customer.specification;


import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.customer.entity.Customer;
import org.springframework.data.jpa.domain.Specification;

public final class CustomerSpecification {
    private CustomerSpecification(){}
    public static Specification<Customer> notDeleted() {
        return (root, query, cb) -> cb.isNull(root.get("removedAt"));
    }
    public static Specification<Customer> hasKeyword(String keyword) {
        String normalized = StringUtils.normalizeLower(keyword);
        if (normalized == null || normalized.isEmpty()) {
            return (root, query, cb) -> cb.conjunction();
        }
        String pattern = "%" + normalized + "%";
        return (root, query, cb) -> cb.or(
                cb.like(cb.lower(root.get("name")), pattern),
                cb.like(cb.lower(root.get("email")), pattern),
                cb.like(cb.lower(root.get("phone")), pattern)
        );
    }
}
