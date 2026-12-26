package com.parkingsystem.modules.staff.mapper;

import com.parkingsystem.modules.staff.dto.request.StaffRequest;
import com.parkingsystem.modules.staff.dto.response.StaffResponse;
import com.parkingsystem.modules.staff.entity.Staff;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StaffMapper {
    @Mapping(source = "account.id", target = "accountId")
    StaffResponse toResponse(Staff staff);
    Staff toEntity(StaffRequest staffRequest);
}
