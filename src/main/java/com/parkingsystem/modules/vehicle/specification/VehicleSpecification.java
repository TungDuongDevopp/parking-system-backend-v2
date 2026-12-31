package com.parkingsystem.modules.vehicle.specification;

import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.vehicle.entity.Vehicle;
import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;
import org.springframework.data.jpa.domain.Specification;

public final class VehicleSpecification {
    private VehicleSpecification() {}

    public static Specification<Vehicle> notDeleted(){
       return (root, criteriaQuery, cb) -> cb.isNull(root.get("removedAt"));
    }
    public static Specification<Vehicle> hasKeyword(String keyword){
        String normalized = StringUtils.normalizeLower(keyword);
        if(normalized == null || normalized.isEmpty()){
            return (root, query, cb) ->cb.conjunction();
        }
        String pattern = "%" + normalized + "%";
        return (root, query, cb) -> cb.or(
                cb.like(cb.lower(root.get("licensePlate")),pattern),
                cb.like(cb.lower(root.get("brand")),pattern),
                cb.like(cb.lower(root.get("color")),pattern),
                cb.like(cb.lower(root.get("description")),pattern)
        );
    }

    public static Specification<Vehicle> hasVehicleType(VehicleType vehicleType){
        if(vehicleType == null){
            return (root, query, cb) -> cb.conjunction();
        }
        return (root, query, cb) -> cb.equal(root.get("vehicleType"), vehicleType);
    }

    public static Specification<Vehicle> hasCustomerId(Long customerId) {
        if (customerId == null) {
            return (root, query, cb) -> cb.conjunction();
        }
        return (root, query, cb) -> cb.equal(root.get("customer").get("id"), customerId);
    }
}
