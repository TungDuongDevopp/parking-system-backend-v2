package com.parkingsystem.modules.parkingarea.specification;

import com.parkingsystem.common.util.SpecificationUtils;
import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.parkingarea.entity.ParkingArea;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingAreaStatus;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingAreaType;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingMode;
import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;
import org.springframework.data.jpa.domain.Specification;

public final class AreaSpecification {
    private AreaSpecification() {
    }
    public static Specification<ParkingArea> notDeleted() {
        return (root, query, cb) -> cb.isNull(root.get("removedAt"));
    }
    public static Specification<ParkingArea> hasKeyword(String keyword){
        String normalized = StringUtils.normalizeLower(keyword);
        if(normalized == null || normalized.isEmpty()){
            return (root, query, cb) ->cb.conjunction();
        }
        String pattern = "%" + normalized + "%";
        return (root, query, cb) -> cb.or(
                cb.like(cb.lower(root.get("name")),pattern),
                cb.like(cb.lower(root.get("parkingCode")),pattern),
                cb.like(cb.lower(root.get("location")),pattern),
                cb.like(cb.lower(root.get("description")),pattern)
        );
    }
    public static Specification<ParkingArea> hasStatus(ParkingAreaStatus status){
        if(status == null){
            return (root, query, cb) -> cb.conjunction();
        }
        return (root, query, cb) -> cb.equal(root.get("status"), status);
    }

    public static Specification<ParkingArea> hasVehicleType(VehicleType vehicleType) {
        if (vehicleType == null) {
            return (root, query, cb) -> cb.conjunction();
        }
        return (root, query, cb) -> cb.equal(root.get("vehicleType"), vehicleType);
    }

    public static Specification<ParkingArea> hasParkingMode(ParkingMode parkingMode) {
        if (parkingMode == null) {
            return (root, query, cb) -> cb.conjunction();
        }
        return (root, query, cb) -> cb.equal(root.get("parkingMode"), parkingMode);
    }

    public static Specification<ParkingArea> hasAreaType(ParkingAreaType areaType) {
        if (areaType == null) {
            return (root, query, cb) -> cb.conjunction();
        }
        return (root, query, cb) -> cb.equal(root.get("areaType"), areaType);
    }

    public static Specification<ParkingArea> hasCapacityRange(Integer minCapacity, Integer maxCapacity) {
        return SpecificationUtils.between("capacity", minCapacity, maxCapacity);
    }

    public static Specification<ParkingArea> hasCurrentOccupancy(Integer minOccupancy, Integer maxOccupancy) {
        return SpecificationUtils.between("currentOccupancy", minOccupancy, maxOccupancy);
    }

}
