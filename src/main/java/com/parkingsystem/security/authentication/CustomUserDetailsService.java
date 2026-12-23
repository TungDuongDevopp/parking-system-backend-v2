package com.parkingsystem.security.authentication;

import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.account.entity.enumerate.AccountStatus;
import com.parkingsystem.modules.account.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@NullMarked
public class CustomUserDetailsService implements UserDetailsService {
    private final AccountRepository accountRepository;

    @Override
    public UserDetails loadUserByUsername(String identifier) throws UsernameNotFoundException {
        String normalizedIdentifier = StringUtils.trim(identifier);
        Account account = accountRepository
                .findByUsernameOrEmailAndStatusNot(normalizedIdentifier, AccountStatus.DELETED)
                .orElseThrow(() -> new UsernameNotFoundException("Account not found"));

        return new CustomUserDetails(account);
    }


    public UserDetails loadUserByAccountId(Long accountId) throws UsernameNotFoundException {
        Account account = accountRepository
                .findByIdAndStatusNot(accountId, AccountStatus.DELETED)
                .orElseThrow(() -> new UsernameNotFoundException("Account not found"));

        return new CustomUserDetails(account);
    }
}
