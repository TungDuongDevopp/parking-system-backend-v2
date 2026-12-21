package com.parkingsystem.modules.account.mapper;

import com.parkingsystem.modules.account.dto.request.AccountRequest;
import com.parkingsystem.modules.account.dto.response.AccountResponse;
import com.parkingsystem.modules.account.entity.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AccountMapper {
    @Mapping(source = "role.id",target = "roleId")
    @Mapping(source = "avatarFile.id", target = "avatarFileId")
    AccountResponse toResponse(Account account);
    Account toEntity(AccountRequest accountRequest);

}
