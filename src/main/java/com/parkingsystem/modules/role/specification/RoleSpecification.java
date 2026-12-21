package com.parkingsystem.modules.role.specification;

import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.role.entity.Role;
import org.springframework.data.jpa.domain.Specification;

public final class RoleSpecification {

    private RoleSpecification() {
    }

    public static Specification<Role> notDeleted() {
        return (root, query, cb) -> cb.isNull(root.get("removedAt"));
    }

    public static Specification<Role> hasKeyword(String keyword) {
        String normalized = StringUtils.normalizeLower(keyword);
        if (normalized == null || normalized.isEmpty()) {
            return (root, query, cb) -> cb.conjunction();
        }
        String pattern = "%" + normalized + "%";
        return (root, query, cb) -> cb.or(
                cb.like(cb.lower(root.get("name")), pattern),
                cb.like(cb.lower(root.get("description")), pattern)
        );
    }
}
