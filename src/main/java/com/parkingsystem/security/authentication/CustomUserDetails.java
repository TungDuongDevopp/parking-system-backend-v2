package com.parkingsystem.security.authentication;

import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.account.entity.enumerate.AccountStatus;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;


@NullMarked
public record CustomUserDetails(Account account) implements UserDetails {
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(
                new SimpleGrantedAuthority(
                        "ROLE_" + account.getRole().getName()
                )
        );
    }

    @Override
    public @Nullable String getPassword() {
        return account.getPassword();
    }

    @Override
    public String getUsername() {
        return account.getUsername();
    }

    public Long getId() {
        return account.getId();
    }

    public String getEmail() {
        return account.getEmail();
    }

    @Override
    public boolean isAccountNonLocked() {
        AccountStatus status = account.getStatus();
        return status != AccountStatus.LOCKED && status != AccountStatus.BANNED;
    }

    @Override
    public boolean isEnabled() {
        AccountStatus status = account.getStatus();
        return status == AccountStatus.ACTIVE || status == AccountStatus.INACTIVE;
    }
}
