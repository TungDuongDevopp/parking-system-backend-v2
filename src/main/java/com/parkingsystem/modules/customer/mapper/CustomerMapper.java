package com.parkingsystem.modules.customer.mapper;

import com.parkingsystem.modules.customer.dto.request.CustomerRequest;
import com.parkingsystem.modules.customer.dto.response.CustomerResponse;
import com.parkingsystem.modules.customer.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    Customer toEntity(CustomerRequest customerRequest);
    @Mapping(source = "account.id",target = "accountId")
    CustomerResponse toResponse(Customer customer);
}
