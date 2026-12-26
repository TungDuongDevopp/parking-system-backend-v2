package com.parkingsystem.modules.account.specification;

import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.account.entity.enumerate.AccountStatus;
import org.springframework.data.jpa.domain.Specification;

public final class AccountSpecification {

    private AccountSpecification() {
    }

    public static Specification<Account> notDeleted() {
        return (root, query, cb) -> cb.notEqual(root.get("status"), AccountStatus.DELETED);
    }

    public static Specification<Account> hasKeyword(String keyword) {
        String normalized = StringUtils.normalizeLower(keyword);
        if (normalized == null || normalized.isEmpty()) {
            return (root, query, cb) -> cb.conjunction();
        }
        String pattern = "%" + normalized + "%";
        return (root, query, cb) -> cb.or(
                cb.like(cb.lower(root.get("username")), pattern),
                cb.like(cb.lower(root.get("email")), pattern)
        );
    }

    public static Specification<Account> hasStatus(AccountStatus status) {
        if (status == null) {
            return (root, query, cb) -> cb.conjunction();
        }
        return (root, query, cb) -> cb.equal(root.get("status"), status);
    }

    public static Specification<Account> hasRoleId(Long roleId) {
        if (roleId == null) {
            return (root, query, cb) -> cb.conjunction();
        }
        return (root, query, cb) -> cb.equal(root.get("role").get("id"), roleId);
    }

    public static Specification<Account> hasRoleName(String roleName) {
        String normalized = StringUtils.normalizeLower(roleName);
        if (normalized == null || normalized.isEmpty()) {
            return (root, query, cb) -> cb.conjunction();
        }
        return (root, query, cb) -> cb.equal(root.get("role").get("name"), normalized);
    }
}
