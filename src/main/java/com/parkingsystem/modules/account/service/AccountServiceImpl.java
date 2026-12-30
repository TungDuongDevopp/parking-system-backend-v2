package com.parkingsystem.modules.account.service;

import com.parkingsystem.common.exception.*;
import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.account.dto.request.AccountFilterRequest;
import com.parkingsystem.modules.account.dto.request.AccountRequest;
import com.parkingsystem.modules.account.dto.request.ChangePasswordRequest;
import com.parkingsystem.modules.account.dto.request.ChangeStatusRequest;
import com.parkingsystem.modules.account.dto.response.AccountResponse;
import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.account.entity.enumerate.AccountStatus;
import com.parkingsystem.modules.account.mapper.AccountMapper;
import com.parkingsystem.modules.account.repository.AccountRepository;
import com.parkingsystem.modules.account.specification.AccountSpecification;
import com.parkingsystem.modules.auth.dto.request.RegisterRequest;
import com.parkingsystem.modules.customer.dto.request.CustomerRequest;
import com.parkingsystem.modules.customer.service.CustomerService;
import com.parkingsystem.modules.refreshtoken.service.RefreshTokenService;
import com.parkingsystem.modules.role.entity.Role;
import com.parkingsystem.modules.role.repository.RoleRepository;
import com.parkingsystem.security.authentication.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

import static com.parkingsystem.common.util.UserDetailUtil.getCurrentUserDetails;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final RefreshTokenService refreshTokenService;
    private final CustomerService customerService;
    private static final Map<AccountStatus, Set<AccountStatus>> ALLOWED_TRANSITIONS = Map.of(
            AccountStatus.ACTIVE, EnumSet.of(AccountStatus.LOCKED, AccountStatus.BANNED),
            AccountStatus.LOCKED, EnumSet.of(AccountStatus.ACTIVE)
    );
    @Override
    @Transactional(readOnly = true)
    public Page<AccountResponse> getAll(Pageable pageable, AccountFilterRequest filter) {
        Specification<Account> spec = AccountSpecification.notDeleted();
        if (filter != null) {
            spec = spec
                    .and(AccountSpecification.hasKeyword(filter.keyword()))
                    .and(AccountSpecification.hasStatus(filter.status()))
                    .and(AccountSpecification.hasRoleId(filter.roleId()))
                    .and(AccountSpecification.hasRoleName(filter.roleName()));
        }
        return accountRepository.findAll(spec, pageable)
                .map(accountMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public AccountResponse getById(Long id) {
        return accountMapper.toResponse(findNonDeletedAccountOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public AccountResponse getMyAccount() {
        CustomUserDetails currentUser = getCurrentUserDetails();
        Account account = findNonDeletedAccountOrThrow(currentUser.getId());
        return accountMapper.toResponse(account);
    }

    @Override
    @Transactional(readOnly = true)
    public Account getActiveStaffAccountOrThrow(Long accountId) {
        Account account = findNonDeletedAccountOrThrow(accountId);
        if(!account.getStatus().equals(AccountStatus.ACTIVE)) {
            throw new InvalidRequestException("Account not found due to not active status");
        }

        if("STAFF".equalsIgnoreCase(account.getRole().getName()) && account.getRole().getRemovedAt() == null){
            return account;
        }
        throw new InvalidRequestException("Account does not have STAFF role");
    }

    @Override
    @Transactional
    public AccountResponse create(AccountRequest accountRequest) {
        Role role = roleRepository.findByIdAndRemovedAtIsNull(accountRequest.roleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + accountRequest.roleId()));
        Account newAccount = initialAccount(
                accountRequest.username(),
                accountRequest.password(),
                accountRequest.email()
        );
        newAccount.setRole(role);
        return accountMapper.toResponse(accountRepository.save(newAccount));
    }

    @Override
    @Transactional
    public AccountResponse register(RegisterRequest registerRequest) {
        Role customerRole = roleRepository.findByNameIgnoreCaseAndRemovedAtIsNull("CUSTOMER")
                .orElseThrow(() -> new ResourceNotFoundException("Default role CUSTOMER not found"));
        Account newAccount = initialAccount(
                registerRequest.username(),
                registerRequest.password(),
                registerRequest.email()
        );
        newAccount.setRole(customerRole);
        Account savedAccount = accountRepository.save(newAccount);
        customerService.create(
                new CustomerRequest(savedAccount.getUsername(), savedAccount.getEmail(), null),
                savedAccount
        );
        return accountMapper.toResponse(savedAccount);
    }

    @Override
    @Transactional
    public void changeStatus(Long id, ChangeStatusRequest request) {
        AccountStatus newStatus = request.status();
        Account account = findNonDeletedAccountOrThrow(id);
        AccountStatus currentStatus = account.getStatus();

        Set<AccountStatus> allowedTargets = ALLOWED_TRANSITIONS.get(currentStatus);
        if (allowedTargets == null || allowedTargets.isEmpty()) {
            throw new InvalidStateTransitionException(
                    "Account in status " + currentStatus + " cannot be changed via this endpoint"
            );
        }
        if (!allowedTargets.contains(newStatus)) {
            throw new InvalidStateTransitionException(
                    "Cannot change account status from " + currentStatus + " to " + newStatus
            );
        }

        account.setStatus(newStatus);
        if (newStatus == AccountStatus.LOCKED || newStatus == AccountStatus.BANNED) {
            refreshTokenService.revokeAllTokensByAccountId(account.getId(), getCurrentUserDetails().getId());
        }
    }

    @Override
    @Transactional
    public void changePassword(ChangePasswordRequest changePasswordRequest) {
        CustomUserDetails currentUser = getCurrentUserDetails();
        Account account = findNonDeletedAccountOrThrow(currentUser.getId());
        String oldPassword = changePasswordRequest.oldPassword();
        String newPassword = changePasswordRequest.newPassword();
        if(!passwordEncoder.matches(oldPassword,currentUser.getPassword())) {
            throw new BadCredentialsException("Current password is incorrect");
        }
        if(passwordEncoder.matches(newPassword,currentUser.getPassword())) {
            throw new BusinessException(ErrorCode.BUSINESS_CONFLICT,"New password must be different from current password");
        }
        account.setPassword(passwordEncoder.encode(newPassword));
        refreshTokenService.revokeAllTokensByAccountId(account.getId());
    }
    @Override
    @Transactional
    public void deleteById(Long id) {
        Long currentAdminId = getCurrentUserDetails().getId();
        Account targetAccount = findNonDeletedAccountOrThrow(id);
        targetAccount.setStatus(AccountStatus.DELETED);
        refreshTokenService.revokeAllTokensByAccountId(targetAccount.getId(), currentAdminId);
        accountRepository.save(targetAccount);
    }

    @Override
    @Transactional
    public void deleteMe() {
        CustomUserDetails currentUser = getCurrentUserDetails();
        Account account = findNonDeletedAccountOrThrow(currentUser.getId());

        boolean isCustomer = "CUSTOMER".equalsIgnoreCase(account.getRole().getName());
        if (!isCustomer) {
            throw new ForbiddenException("Only customer accounts are allowed to self-delete");
        }

        account.setStatus(AccountStatus.DELETED);
        refreshTokenService.revokeAllTokensByAccountId(account.getId());
        accountRepository.save(account);
    }

    //======================================================== HELPER ==================================================

    private Account findNonDeletedAccountOrThrow(Long id){
        return accountRepository.findByIdAndStatusNot(id, AccountStatus.DELETED).orElseThrow(()-> new ResourceNotFoundException("Account not found with id: "+id));
    }

    private Account initialAccount(String username, String password, String email) {
        String normalizedUsername = StringUtils.trim(username);
        String normalizedEmail = StringUtils.normalizeLower(email);

        if (normalizedUsername != null && normalizedUsername.contains("@")) {
            throw new InvalidRequestException("Username cannot be an email");
        }
        if (accountRepository.existsByEmailAndStatusNot(normalizedEmail, AccountStatus.DELETED)) {
            throw new ResourceDuplicateException("Email already in use");
        }
        if (accountRepository.existsByUsernameAndStatusNot(normalizedUsername, AccountStatus.DELETED)) {
            throw new ResourceDuplicateException("Username already in use");
        }

        Account account = new Account();
        account.setUsername(normalizedUsername);
        account.setPassword(passwordEncoder.encode(password));
        account.setEmail(normalizedEmail);
        account.setStatus(AccountStatus.ACTIVE);
        return account;
    }

}
