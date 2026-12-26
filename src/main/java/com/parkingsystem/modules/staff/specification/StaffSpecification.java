package com.parkingsystem.modules.staff.specification;

import com.parkingsystem.common.util.SpecificationUtils;
import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.staff.entity.Staff;

import com.parkingsystem.modules.staff.entity.enumerate.StaffStatus;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public final class StaffSpecification {
    private StaffSpecification() {}

    public static Specification<Staff> notDeleted() {
        return (root, query, cb) -> cb.isNull(root.get("removedAt"));
    }
    public static Specification<Staff> hasKeyword(String keyword){
        String normalized = StringUtils.normalizeLower(keyword);
        if(normalized == null || normalized.isEmpty()){
            return (root, query, cb) ->cb.conjunction();
        }
        String pattern = "%" + normalized + "%";
        return (root, query, cb) -> cb.or(
                cb.like(cb.lower(root.get("name")),pattern),
                cb.like(cb.lower(root.get("email")),pattern),
                cb.like(cb.lower(root.get("phone")),pattern),
                cb.like(cb.lower(root.get("address")),pattern)
        );
    }
    public static Specification<Staff> hasStatus(StaffStatus status){
        if(status == null){
            return (root, query, cb) -> cb.conjunction();
        }
        return (root, query, cb) -> cb.equal(root.get("status"), status);
    }

    public static Specification<Staff> hasHiredRange(LocalDate from, LocalDate to) {
        return SpecificationUtils.between("hiredDate", from, to);
    }

    public static Specification<Staff> hasBirthdayRange(LocalDate from, LocalDate to) {
        return SpecificationUtils.between("dateOfBirth", from, to);
    }

}
