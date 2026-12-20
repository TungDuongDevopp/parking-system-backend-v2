package com.parkingsystem.modules.role.specification;

import com.parkingsystem.modules.role.entity.Role;
import org.springframework.data.jpa.domain.Specification;

import java.util.Locale;

public final class RoleSpecification {

    private RoleSpecification() {
    }

    public static Specification<Role> notDeleted() {
        return (root, query, cb) -> cb.isNull(root.get("removedAt"));
    }

    public static Specification<Role> hasKeyword(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return null;
        }
        String pattern = "%" + keyword.trim().toLowerCase(Locale.ROOT) + "%";
        return (root, query, cb) -> cb.or(
                cb.like(cb.lower(root.get("name")), pattern),
                cb.like(cb.lower(root.get("description")), pattern)
        );
    }
}
