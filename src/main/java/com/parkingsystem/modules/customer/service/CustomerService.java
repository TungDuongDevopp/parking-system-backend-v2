package com.parkingsystem.modules.customer.service;

import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.customer.dto.request.CustomerRequest;
import com.parkingsystem.modules.customer.dto.request.CustomerUpdateRequest;
import com.parkingsystem.modules.customer.dto.response.CustomerResponse;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface CustomerService {
    CustomerResponse getById(Long id);
    CustomerResponse update(Long id, CustomerUpdateRequest request);
    CustomerResponse create(CustomerRequest request, Account account);
    Page<CustomerResponse> findAll(String keyword, Pageable pageable);
    void delete(Long id);
    CustomerResponse getMyProfile();
    CustomerResponse changeProfile(CustomerUpdateRequest request);
}
