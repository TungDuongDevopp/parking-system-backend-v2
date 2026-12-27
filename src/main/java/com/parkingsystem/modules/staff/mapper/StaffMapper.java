package com.parkingsystem.modules.staff.mapper;

import com.parkingsystem.modules.staff.dto.request.StaffRequest;
import com.parkingsystem.modules.staff.dto.response.StaffResponse;
import com.parkingsystem.modules.staff.entity.Staff;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface StaffMapper {
    @Mapping(source = "account.id", target = "accountId")
    @Mapping(source = "gender", target = "gender", qualifiedByName = "mapGender")
    StaffResponse toResponse(Staff staff);
    Staff toEntity(StaffRequest staffRequest);

    @Named("mapGender")
    default String mapGender(Boolean gender) {
        if (gender == null) {
            return null;
        }
        return gender ? "Nam" : "Nữ";
    }
}
