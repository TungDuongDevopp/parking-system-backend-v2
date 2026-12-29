package com.parkingsystem.modules.account.service;

import com.parkingsystem.modules.account.dto.request.AccountFilterRequest;
import com.parkingsystem.modules.account.dto.request.AccountRequest;
import com.parkingsystem.modules.account.dto.request.ChangePasswordRequest;
import com.parkingsystem.modules.account.dto.request.ChangeStatusRequest;
import com.parkingsystem.modules.account.dto.response.AccountResponse;
import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.auth.dto.request.RegisterRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AccountService {
    AccountResponse getById(Long id);
    AccountResponse create(AccountRequest accountRequest);
    AccountResponse register(RegisterRequest registerRequest);
    void deleteById(Long id);
    void deleteMe();
    Page<AccountResponse> getAll(Pageable pageable, AccountFilterRequest accountFilterRequest);
    void changeStatus(Long id, ChangeStatusRequest changeStatusRequest);
    void changePassword(ChangePasswordRequest changePasswordRequest);
    AccountResponse getMyAccount();
    Account getActiveStaffAccountOrThrow(Long accountId);
}
