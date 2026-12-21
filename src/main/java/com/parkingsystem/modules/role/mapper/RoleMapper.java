package com.parkingsystem.modules.role.mapper;

import com.parkingsystem.modules.role.dto.request.RoleRequest;
import com.parkingsystem.modules.role.dto.response.RoleResponse;
import com.parkingsystem.modules.role.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RoleMapper {
    RoleResponse toResponse(Role role);
    Role toEntity(RoleRequest roleRequest);


}
