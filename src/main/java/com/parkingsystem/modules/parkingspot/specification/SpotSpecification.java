package com.parkingsystem.modules.parkingspot.specification;

import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingAreaStatus;
import com.parkingsystem.modules.parkingspot.entity.ParkingSpot;
import com.parkingsystem.modules.parkingspot.entity.enumerate.ParkingSpotStatus;
import org.springframework.data.jpa.domain.Specification;

public final class SpotSpecification {
    private SpotSpecification() {}

    public static Specification<ParkingSpot> notDeleted() {
        return (root, query, cb) -> cb.isNull(root.get("removedAt"));
    }
    public static Specification<ParkingSpot> hasKeyword(String keyword){
        String normalized = StringUtils.normalizeLower(keyword);
        if(normalized == null || normalized.isEmpty()){
            return (root, query, cb) ->cb.conjunction();
        }
        String pattern = "%" + normalized + "%";
        return (root, query, cb) -> cb.like(cb.lower(root.get("spotCode")),pattern);

    }
    public static Specification<ParkingSpot> hasStatus(ParkingSpotStatus status){
        if(status == null){
            return (root, query, cb) -> cb.conjunction();
        }
        return (root, query, cb) -> cb.equal(root.get("status"), status);
    }

    public static Specification<ParkingSpot> hasAreaId(Long areaId) {
        if (areaId == null) {
            return (root, query, cb) -> cb.conjunction();
        }
        return (root, query, cb) -> cb.equal(root.get("parkingArea").get("id"), areaId);
    }

    public static Specification<ParkingSpot> hasActiveArea() {
        return (root, query, cb) -> cb.and(
                cb.equal(root.get("parkingArea").get("status"), ParkingAreaStatus.ACTIVE),
                cb.isNull(root.get("parkingArea").get("removedAt"))
        );
    }

}
